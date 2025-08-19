package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import X.C559630LqQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ForceBulletContentParseSlice extends AbstractC579130Mgm<BaseContent> {
    public static volatile ForceBulletContentParseSlice LIZIZ;

    public static ForceBulletContentParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (ForceBulletContentParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ForceBulletContentParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final String LJ() {
        return "bullet_content_parser";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (!TextUtils.equals("good", input.getItemType()) && !TextUtils.equals("game", input.getItemType())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage sharePackage, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (sharePackage.getExtras().getInt("im_msg_type") == 110) {
            String string = sharePackage.getExtras().getString("im_msg_content");
            if (!TextUtils.isEmpty(string)) {
                try {
                    ImBulletViewContent imBulletViewContent = (ImBulletViewContent) GsonUtil.LJ(ImBulletViewContent.class, string);
                    if (imBulletViewContent != null) {
                        imBulletViewContent.setShareId(sharePackage.getExtras().getString("share_id"));
                        return imBulletViewContent;
                    }
                    return imBulletViewContent;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pip1.fac.biz.bul.for54", "pabascon2", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                }
            }
        }
        return null;
    }
}
