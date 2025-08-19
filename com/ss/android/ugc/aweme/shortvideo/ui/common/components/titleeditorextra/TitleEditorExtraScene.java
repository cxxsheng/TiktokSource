package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra;

import X.C1256504p6;
import X.C1386500m4j;
import X.C1473905j4;
import X.C2268221DjV;
import X.C757600Tgx;
import X.C759110TjO;
import X.C759160TjT;
import X.C759220TjZ;
import X.InterfaceC680210QfQ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.widget.VisibilityNotifyDmtTextView;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class TitleEditorExtraScene extends UIScene<C759220TjZ, C1256504p6> implements InterfaceC680210QfQ {
    public static final /* synthetic */ int f = 0;
    public final ObjectContainer a;
    public ViewGroup b;
    public DmtTextView c;
    public DmtTextView d;
    public VisibilityNotifyDmtTextView e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final DmtTextView LLJJIJIIJIL() {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvAtFriends");
        return null;
    }

    public final VisibilityNotifyDmtTextView LLJJIJIL() {
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextView = this.e;
        if (visibilityNotifyDmtTextView != null) {
            return visibilityNotifyDmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvExpandButton");
        return null;
    }

    public final DmtTextView LLJJJ() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvHashTagBtn");
        return null;
    }

    public TitleEditorExtraScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        String str;
        int iIntValue;
        Rect rect;
        Rect rect2;
        Integer num;
        super.onActivityCreated(bundle);
        ViewGroup viewGroup = this.b;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraButtonsLayout");
            viewGroup = null;
        }
        int i = 8;
        viewGroup.setVisibility(8);
        DmtTextView dmtTextViewLLJJJ = LLJJJ();
        if (getUiStates().getState().LIZIZ) {
            i = 0;
        }
        dmtTextViewLLJJJ.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJJ(), new ACListenerS40S0100000_2(this, 3972));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJIJIIJIL(), new ACListenerS40S0100000_2(this, 3973));
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextViewLLJJIJIL = LLJJIJIL();
        C759110TjO c759110TjO = getUiStates().getState().LIZJ;
        if (c759110TjO == null || (str = c759110TjO.LIZ) == null) {
            str = "";
        }
        C759110TjO c759110TjO2 = getUiStates().getState().LIZJ;
        if (c759110TjO2 != null && (num = c759110TjO2.LIZJ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f08064d;
        }
        C759110TjO c759110TjO3 = getUiStates().getState().LIZJ;
        if (c759110TjO3 == null || (rect = c759110TjO3.LJ) == null) {
            rect = new Rect();
        }
        C759110TjO c759110TjO4 = getUiStates().getState().LIZJ;
        if (c759110TjO4 == null || (rect2 = c759110TjO4.LJFF) == null) {
            rect2 = new Rect();
        }
        if (str.length() == 0) {
            visibilityNotifyDmtTextViewLLJJIJIL.setText((CharSequence) null);
            visibilityNotifyDmtTextViewLLJJIJIL.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
        } else {
            visibilityNotifyDmtTextViewLLJJIJIL.setText(str);
            visibilityNotifyDmtTextViewLLJJIJIL.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        visibilityNotifyDmtTextViewLLJJIJIL.setContentDescription(getString(R.string.__res_0x7f112c7b));
        visibilityNotifyDmtTextViewLLJJIJIL.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, 0, 0);
        C1473905j4.LIZ(visibilityNotifyDmtTextViewLLJJIJIL, getString(R.string.__res_0x7f112c7d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJIJIL(), new ACListenerS40S0100000_2(this, 3974));
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            int paddingLeft = LLJJIJIIJIL().getPaddingLeft() / 2;
            int paddingRight = LLJJIJIIJIL().getPaddingRight() / 2;
            int compoundDrawablePadding = LLJJIJIIJIL().getCompoundDrawablePadding() / 3;
            LLJJIJIIJIL().setPadding(paddingLeft, 0, paddingRight, 0);
            LLJJJ().setPadding(paddingLeft, 0, paddingRight, 0);
            LLJJIJIIJIL().setCompoundDrawablePadding(compoundDrawablePadding);
            LLJJJ().setCompoundDrawablePadding(compoundDrawablePadding);
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null) {
            viewGroup2 = viewGroup3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("extraButtonsLayout");
        }
        C757600Tgx.LIZJ(activityRequireActivity, viewGroup2, LLJJJ(), LLJJIJIIJIL(), LLJJIJIL());
        if (getUiStates().getState().LIZ) {
            C759160TjT.LJ(LLJJIJIL());
        } else {
            C759160TjT.LIZ(LLJJIJIL());
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraScene$initEvents$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759220TjZ) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 328), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraScene$initEvents$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759220TjZ) obj).LIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 329), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraScene$initEvents$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759220TjZ) obj).LJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 330), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.n_8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.b = viewGroup;
        View viewRequireViewById2 = requireViewById(R.id.a55);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.c = dmtTextView;
        View viewRequireViewById3 = requireViewById(R.id.a53);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
        this.d = dmtTextView2;
        View viewRequireViewById4 = requireViewById(R.id.h2g);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextView = (VisibilityNotifyDmtTextView) viewRequireViewById4;
        Intrinsics.checkNotNullParameter(visibilityNotifyDmtTextView, "<set-?>");
        this.e = visibilityNotifyDmtTextView;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_title_bottom");
        if (C1386500m4j.LIZ(iLIZ, "TitleEditorExtraScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "TitleEditorExtraScene", new ALambdaS97S0201000_1(iLIZ, inflater, container, 6));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
