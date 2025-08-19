package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo;

import X.AbstractC1314320kCJ;
import X.C1169904b8;
import X.C1314300kCH;
import X.C1314310kCI;
import X.C1314570kCi;
import X.C1314580kCj;
import X.C1314590kCk;
import X.C1314650kCq;
import X.C1316620kG1;
import X.C1316670kG6;
import X.C1316690kG8;
import X.C1316760kGF;
import X.C1319120kK3;
import X.C2130108Ga;
import X.C2160808Rv;
import X.C2160908Rw;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.ab.UserMaskStyleOptExperiment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.fullscreen.FullScreenUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.VideoType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class PreviewVideoPlayFragmentV2 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int g = 0;
    public BaseUserMaskLayout c;
    public C2130108Ga d;
    public C1314300kCH e;
    public final C1314570kCi f = new C2160908Rw() { // from class: X.0kCi
        @Override // X.C2160908Rw
        public final void LIZ() {
            Animator animator;
            BaseUserMaskLayout baseUserMaskLayout = this.LIZ.c;
            if (baseUserMaskLayout != null) {
                baseUserMaskLayout.LIZLLL();
            }
            C2130108Ga c2130108Ga = this.LIZ.d;
            if (c2130108Ga != null && (animator = c2130108Ga.b) != null) {
                animator.start();
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/PreviewVideoPlayFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PreviewVideoPlayFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2130108Ga c2130108Ga = this.d;
        if (c2130108Ga != null) {
            c2130108Ga.LIZJ();
        }
        C1314300kCH c1314300kCH = this.e;
        if (c1314300kCH != null) {
            c1314300kCH.LIZJ();
        }
        BaseUserMaskLayout baseUserMaskLayout = this.c;
        if (baseUserMaskLayout != null) {
            baseUserMaskLayout.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((C1314310kCI) ViewModelProviders.of(this).get(C1314310kCI.class)).a.observe(this, new C1169904b8(new ALambdaS912S0100000_28(this, 77)));
        C2130108Ga c2130108Ga = this.d;
        if (c2130108Ga != null) {
            c2130108Ga.LJFF(view);
        }
        C1314300kCH c1314300kCH = this.e;
        if (c1314300kCH != null) {
            c1314300kCH.LJFF(view);
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kCH] */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.0kCh] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        final PreviewVideoConfig previewVideoConfig;
        boolean z;
        boolean z2;
        boolean z3;
        final boolean z4;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final Context context = getContext();
        BaseUserMaskLayout c1319120kK3 = null;
        if (context == null) {
            return null;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (previewVideoConfig = (PreviewVideoConfig) arguments.getParcelable("preview_config")) != null) {
            C1314570kCi actionListener = this.f;
            Intrinsics.checkNotNullParameter(actionListener, "actionListener");
            if (previewVideoConfig.b == RemindType.Sleep) {
                z = true;
            } else {
                z = false;
            }
            if (previewVideoConfig.c != VideoType.CustomSingle) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) previewVideoConfig.a);
            if (str == null) {
                str = "";
            }
            C1316670kG6 c1316670kG6LIZ = C1316620kG1.LIZ(z);
            C1316760kGF c1316760kGF = new C1316760kGF(UserMaskScene.PREVIEW, this, str, null, new C1314580kCj(z, Boolean.valueOf(z2)), new C1316690kG8("", c1316670kG6LIZ.LIZ, c1316670kG6LIZ.LIZIZ, "", ""), new C1314590kCk(false, false), new C2160808Rv("", ""), new C1314650kCq(""));
            if (((Number) UserMaskStyleOptExperiment.LIZ.getValue()).intValue() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                c1319120kK3 = new FullScreenUserMaskLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1319120kK3, new ViewGroup.LayoutParams(-1, -1));
                c1319120kK3.LIZJ(c1316760kGF, actionListener);
            } else {
                c1319120kK3 = new C1319120kK3(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1319120kK3, new ViewGroup.LayoutParams(-1, -1));
                c1319120kK3.LIZJ(c1316760kGF, actionListener);
            }
            this.c = c1319120kK3;
            c1319120kK3.getView();
            this.d = new C2130108Ga();
            BaseUserMaskLayout baseUserMaskLayout = this.c;
            Intrinsics.checkNotNull(baseUserMaskLayout);
            final C1316760kGF currentModel = baseUserMaskLayout.getCurrentModel();
            if (previewVideoConfig.c == VideoType.OfficialRandom) {
                z4 = true;
            } else {
                z4 = false;
            }
            final ?? r7 = new AbstractC1314320kCJ(context, currentModel, z4) { // from class: X.0kCh
                public final C1316760kGF LIZIZ;
                public final boolean LIZJ;

                @Override // X.AbstractC1314320kCJ
                public final int LIZIZ() {
                    return 0;
                }

                @Override // X.AbstractC1314320kCJ
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.AbstractC1314320kCJ
                public final int LJFF() {
                    return 0;
                }

                @Override // X.AbstractC1314320kCJ
                public final String LIZ() {
                    return this.LIZIZ.LJFF.LIZIZ;
                }

                @Override // X.AbstractC1314320kCJ
                public final String LJ() {
                    if (this.LIZJ) {
                        return "设定随机提醒样式";
                    }
                    return "设定为提醒样式";
                }

                @Override // X.AbstractC1314320kCJ
                public final String LIZJ() {
                    C1316760kGF c1316760kGF2 = this.LIZIZ;
                    if (c1316760kGF2.LJ.LIZ) {
                        return c1316760kGF2.LJFF.LIZJ;
                    }
                    String strLJIIJJI = C1316320kFX.LJIIJJI(c1316760kGF2.LJFF.LIZJ);
                    if (strLJIIJJI == null) {
                        return "已到达你设置的休息时间";
                    }
                    return strLJIIJJI;
                }

                @Override // X.AbstractC1314320kCJ
                public final C1314450kCW LJI(C1314450kCW origin) {
                    Intrinsics.checkNotNullParameter(origin, "origin");
                    if (this.LIZJ) {
                        return C1314470kCY.LIZ(origin);
                    }
                    return origin;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(currentModel, "userMaskModel");
                    this.LIZIZ = currentModel;
                    this.LIZJ = z4;
                }
            };
            final String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) previewVideoConfig.a);
            this.e = new EditSelectVideoModule(previewVideoConfig, str2, r7, this) { // from class: X.0kCH
                @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule
                public final int LJI() {
                    return R.id._317_res_0x7f0ac2cc;
                }

                @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule
                public final int LJII() {
                    return R.id._312_res_0x7f0ac2c7;
                }

                @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule
                public final int LJIIIIZZ() {
                    return R.id._311_res_0x7f0ac2c6;
                }

                @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule
                public final int LJIIL() {
                    return R.id._32b_res_0x7f0ac2d4;
                }

                @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule
                public final int LJIILIIL() {
                    return R.id._32a_res_0x7f0ac2d3;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.id._318_res_0x7f0ac2cd, previewVideoConfig, str2, r7, this);
                    Intrinsics.checkNotNullParameter(previewVideoConfig, "videoConfig");
                    Intrinsics.checkNotNullParameter(r7, "widgetsConfig");
                    Intrinsics.checkNotNullParameter(this, "fragment");
                }
            };
            C2130108Ga c2130108Ga = this.d;
            if (c2130108Ga != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1319120kK3, R.id._318_res_0x7f0ac2cd);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                c2130108Ga.LIZIZ(context, inflater, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            C1314300kCH c1314300kCH = this.e;
            if (c1314300kCH != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1319120kK3, R.id._318_res_0x7f0ac2cd);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                c1314300kCH.LIZIZ(context, inflater, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        return c1319120kK3;
    }
}
