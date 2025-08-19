package com.ss.android.ugc.aweme.story.profile.view;

import X.C1232604lF;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StoryBottomSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1232604lF Companion = new Object() { // from class: X.04lF
    };
    public SlideStoryMoreOpinionsMenuListener listener;
    public TextView menuCancel;
    public TextView menuDelete;
    public TextView menuSaveToFile;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/story/profile/view/StoryBottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StoryBottomSheetFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SlideStoryMoreOpinionsMenuListener slideStoryMoreOpinionsMenuListener = this.listener;
        if (slideStoryMoreOpinionsMenuListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            slideStoryMoreOpinionsMenuListener = null;
        }
        slideStoryMoreOpinionsMenuListener.onDismissMenu();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120a58);
    }

    @JvmStatic
    public static final StoryBottomSheetFragment newInstance(SlideStoryMoreOpinionsMenuListener listener) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        StoryBottomSheetFragment storyBottomSheetFragment = new StoryBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("listener", listener);
        storyBottomSheetFragment.setArguments(bundle);
        return storyBottomSheetFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("listener");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.story.profile.view.SlideStoryMoreOpinionsMenuListener");
            this.listener = (SlideStoryMoreOpinionsMenuListener) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = this.menuSaveToFile;
        SlideStoryMoreOpinionsMenuListener slideStoryMoreOpinionsMenuListener = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuSaveToFile");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4082));
        TextView textView2 = this.menuDelete;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuDelete");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4083));
        TextView textView3 = this.menuCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuCancel");
            textView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 4084));
        SlideStoryMoreOpinionsMenuListener slideStoryMoreOpinionsMenuListener2 = this.listener;
        if (slideStoryMoreOpinionsMenuListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            slideStoryMoreOpinionsMenuListener = slideStoryMoreOpinionsMenuListener2;
        }
        slideStoryMoreOpinionsMenuListener.onPopMenu();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c2, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qre);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.menuSaveToFile = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qrd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.menuDelete = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qrc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.menuCancel = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView = null;
        if (IExternalService.Companion.getOrNull() == null) {
            TextView textView2 = this.menuSaveToFile;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuSaveToFile");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        TextView textView3 = this.menuSaveToFile;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuSaveToFile");
        } else {
            textView = textView3;
        }
        textView.setVisibility(0);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
