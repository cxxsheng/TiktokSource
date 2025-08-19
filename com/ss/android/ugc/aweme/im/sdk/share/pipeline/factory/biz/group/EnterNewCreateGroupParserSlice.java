package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.group;

import X.AbstractC1845090y0O;
import X.C1740710vI2;
import X.C1847130y3g;
import X.C218900m8;
import X.C579520MhP;
import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EnterNewCreateGroupParserSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile EnterNewCreateGroupParserSlice LIZIZ;

    public static EnterNewCreateGroupParserSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (EnterNewCreateGroupParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EnterNewCreateGroupParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        final List<IMContact> list = shareContext.LJ;
        SharePackage sharePackage = shareContext.LIZJ;
        final Context contextLIZJ = C1740710vI2.LIZJ();
        if (contextLIZJ == null) {
            return;
        }
        final String string = sharePackage.getExtras().getString("enter_from");
        final String string2 = sharePackage.getExtras().getString("enter_method");
        Task.delay(500L).continueWith(new Continuation() { // from class: X.0Lqo
            @Override // bolts.Continuation
            public final Object then(Task task) {
                IMChatShareHelper.LJIIJ(IMChatShareHelper.LIZ, contextLIZJ, list, string2, string, null, null, 48);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        SharePackage sharePackage = shareContext.LIZJ;
        if (!TextUtils.equals(sharePackage.getExtras().getString("click_from"), "create_group") && !TextUtils.equals(sharePackage.getExtras().getString("is_with_create_group"), ProfileManager.VERSION)) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = C218900m8.LIZ;
        if (!C218900m8.LIZ || !z) {
            return false;
        }
        if (!Intrinsics.areEqual(sharePackage.getItemType(), PlatformAbility.LIZIZ.getAvTools().LJIIL()) && !Intrinsics.areEqual(sharePackage.getItemType(), "aweme") && ((!Intrinsics.areEqual(sharePackage.getItemType(), "story_video") && !Intrinsics.areEqual(sharePackage.getItemType(), "pic")) || !Intrinsics.areEqual("video_edit_page", sharePackage.getExtras().getString("enter_from")))) {
            return false;
        }
        return true;
    }
}
