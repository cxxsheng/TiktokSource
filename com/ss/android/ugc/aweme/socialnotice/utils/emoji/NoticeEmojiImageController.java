package com.ss.android.ugc.aweme.socialnotice.utils.emoji;

import X.C1037030cz4;
import X.C1044620dBJ;
import X.C1066820dl7;
import X.C1066830dl8;
import X.C1317804yz;
import X.C1317904z0;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageNoticeSettings;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class NoticeEmojiImageController {
    public static final C1066820dl7 LJIIJ = new C1066820dl7();
    public static final int LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Map<String, Boolean> LJIIL = new LinkedHashMap();
    public static final C1066830dl8 LJIILIIL = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0dl8
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "NoticeEmojiImageController";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            NoticeEmojiImageController.LJIIJ.getClass();
            C1066820dl7.LIZ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            NoticeEmojiImageController.LJIIJ.getClass();
            C1066820dl7.LIZ();
        }
    };
    public ViewGroup LIZ;
    public List<RemoteImageView> LIZIZ;
    public RemoteImageView LIZJ;
    public RemoteImageView LIZLLL;
    public RemoteImageView LJ;
    public View LJFF;
    public TextView LJI;
    public INoticeMobParams LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 724));

    public final String LIZ() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final int LIZIZ() {
        return ((Number) this.LJIIIZ.getValue()).intValue();
    }

    public static void LIZLLL(RemoteImageView remoteImageView) {
        RoundingParams roundingParams;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (remoteImageView != null) {
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (hierarchy == null || (roundingParams = hierarchy.getRoundingParams()) == null) {
                roundingParams = new RoundingParams();
            }
            Context context = remoteImageView.getContext();
            if (context != null) {
                roundingParams.setBorderWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                roundingParams.setCornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (TiktokSkinHelper.isNightMode()) {
                    if (IMProxy.get().getExperimentService().LLIIII()) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = IMProxy.get().getExperimentService().LLFZ();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
                    }
                    roundingParams.setOverlayColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06009d));
                } else {
                    roundingParams.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
                }
                GenericDraweeHierarchy hierarchy2 = remoteImageView.getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setRoundingParams(roundingParams);
                }
            }
        }
    }

    public final void LJI(List<CommentImageStruct> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (!((Boolean) CommentMultiImageNoticeSettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (this.LJFF == null) {
            ViewGroup viewGroup = this.LIZ;
            TextView textView = null;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.scs)) != null) {
                C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                c1317904z0LIZ.LIZ(R.color.__res_0x7f0601ef);
                c1317904z0LIZ.LIZJ.setCornerRadius(TypedValue.applyDimension(1, (float) 3.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                c1317904z0LIZ.LIZJ();
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.sct);
            }
            this.LJI = textView;
        }
        if (list.size() > 1) {
            if (C1037030cz4.LIZ()) {
                if (list.size() > 3) {
                    View view = this.LJFF;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    TextView textView2 = this.LJI;
                    if (textView2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('+');
                        sb.append(list.size() - 3);
                        textView2.setText(StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                return;
            }
            ViewGroup viewGroup3 = this.LIZ;
            if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.scu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.LJFF);
            View view2 = this.LJFF;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView3 = this.LJI;
            if (textView3 == null) {
                return;
            }
            textView3.setText("+" + (list.size() - 1));
            return;
        }
        View view3 = this.LJFF;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    public final void LIZJ(ViewGroup viewGroup, RemoteImageView remoteImageView) {
        RemoteImageView remoteImageView2;
        this.LIZ = viewGroup;
        RemoteImageView remoteImageView3 = null;
        if (viewGroup != null) {
            remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.scq);
        } else {
            remoteImageView2 = null;
        }
        this.LIZLLL = remoteImageView2;
        if (viewGroup != null) {
            remoteImageView3 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.scr);
        }
        this.LJ = remoteImageView3;
        LIZLLL(remoteImageView);
        this.LIZJ = remoteImageView;
        this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(remoteImageView, this.LIZLLL, this.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015 A[PHI: r1
      0x0015: PHI (r1v2 float) = (r1v1 float), (r1v5 float) binds: [B:5:0x000c, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r5, int r6) {
        /*
            r4 = this;
            if (r5 <= 0) goto L3e
            if (r6 <= 0) goto L3e
            float r3 = (float) r5
            float r0 = (float) r6
            float r3 = r3 / r0
            r1 = 1068022319(0x3fa8ba2f, float:1.3181819)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L15
            r1 = 1061303543(0x3f4234f7, float:0.7586207)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L16
        L15:
            r3 = r1
        L16:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2d
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r4.LIZJ
            int r1 = r4.LIZIZ()
            int r0 = r4.LIZIZ()
            float r0 = (float) r0
            float r0 = r0 / r3
            int r0 = (int) r0
            X.C1044620dBJ.LJJJLZIJ(r1, r0, r2)
            return
        L2d:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r4.LIZJ
            int r0 = r4.LIZIZ()
            float r0 = (float) r0
            float r0 = r0 * r3
            int r1 = (int) r0
            int r0 = r4.LIZIZ()
            X.C1044620dBJ.LJJJLZIJ(r1, r0, r2)
            return
        L3e:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r4.LIZJ
            int r1 = r4.LIZIZ()
            int r0 = r4.LIZIZ()
            X.C1044620dBJ.LJJJLZIJ(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController.LJFF(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.ss.android.ugc.aweme.emoji.model.Emoji r11, java.util.List r12, boolean r13, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams r14) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController.LJ(com.ss.android.ugc.aweme.emoji.model.Emoji, java.util.List, boolean, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams):boolean");
    }
}
