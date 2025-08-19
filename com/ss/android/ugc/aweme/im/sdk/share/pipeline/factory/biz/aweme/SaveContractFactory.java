package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.C1847130y3g;
import X.C579520MhP;
import X.C580370Mim;
import X.InterfaceC2397151Ily;
import Y.ACallableS400S0100000_13;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SaveContractFactory implements AfterSendSliceFactory<BaseContent> {
    public static volatile SaveContractFactory LIZ;

    public static SaveContractFactory LJ() {
        if (LIZ == null) {
            synchronized (SaveContractFactory.class) {
                if (LIZ == null) {
                    LIZ = new SaveContractFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return new C580370Mim<C579520MhP<BaseContent>>() { // from class: X.0Mj0
            @Override // X.C580370Mim
            public final void LIZIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                ImTask.callInBackground("SaveContractPipeLine_effect", new ACallableS400S0100000_13(shareContext, 19));
                if (C1748690vUu.LIZIZ(shareContext.LJ)) {
                    try {
                        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJJLZIJ(shareContext.LJ.get(0));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pip1.fac.biz.aw.sav13", "ef", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        IMContact.UserSource userSource;
        boolean z;
        IMContact iMContact;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        boolean zAreEqual = Intrinsics.areEqual(shareContext.LIZJ.getItemType(), "aweme");
        List<IMContact> list = shareContext.LJ;
        if (list != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            userSource = iMContact.getUserSource();
        } else {
            userSource = null;
        }
        if (userSource != IMContact.UserSource.Flow) {
            z = true;
        } else {
            z = false;
        }
        if (!zAreEqual || !z) {
            return false;
        }
        return true;
    }
}
