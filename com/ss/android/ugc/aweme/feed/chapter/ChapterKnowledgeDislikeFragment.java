package com.ss.android.ugc.aweme.feed.chapter;

import X.AnonymousClass0507;
import X.AnonymousClass0509;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterKnowledgeConfigSettings;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes23.dex */
public final class ChapterKnowledgeDislikeFragment extends DialogFragment implements SceneInterface {
    public static final AnonymousClass0509 Companion = new Object() { // from class: X.0509
    };
    public static final String TAG = "ChapterKnowledgeDislikeFragment";
    public Aweme aweme;
    public ImageView btnClose;
    public ViewGroup btnContainer;
    public DuxButton btnSubmit;
    public ViewGroup container;
    public TextView editNumTip;
    public boolean isLandMode;
    public Function0<Unit> onFeedbackSubmitted;
    public EditText otherInputEdit;
    public int chapterIndex = -1;
    public int knowledgeIndex = -1;
    public String enterFrom = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/chapter/ChapterKnowledgeDislikeFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChapterKnowledgeDislikeFragment";
    }

    public final Function0<Unit> getOnFeedbackSubmitted() {
        return this.onFeedbackSubmitted;
    }

    private final void setupListeners() {
        ImageView imageView = this.btnClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2056));
        }
        DuxButton duxButton = this.btnSubmit;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 2057));
        }
    }

    public final boolean hasOtherInput() {
        boolean z;
        Editable text;
        EditText editText = this.otherInputEdit;
        if (editText != null && (text = editText.getText()) != null && text.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean hasSelectedButton() {
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup = this.btnContainer;
        if (viewGroup != null) {
            childCount = viewGroup.getChildCount();
        } else {
            childCount = 0;
        }
        for (int realIndex = getRealIndex(0); realIndex < childCount; realIndex++) {
            ViewGroup viewGroup2 = this.btnContainer;
            if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, realIndex)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxTextView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.isSelected()) {
                return true;
            }
        }
        return false;
    }

    private final void mobFeedbackShow() {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("message", CollectionsKt___CollectionsKt.joinToString$default(((AnonymousClass0507) ChapterKnowledgeConfigSettings.LIZ.getValue()).LIZ(), null, null, null, 0, null, null, 63, null));
        eventMapBuilderNewBuilder.appendParam("chapter_index_click", this.chapterIndex);
        eventMapBuilderNewBuilder.appendParam("knowledge_index_click", this.knowledgeIndex);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_feedback_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "mobFeedbackShow", "()V", "0");
    }

    public final String getSelectedMsg() {
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        StringBuilder sb = new StringBuilder();
        ViewGroup viewGroup = this.btnContainer;
        if (viewGroup != null) {
            childCount = viewGroup.getChildCount();
        } else {
            childCount = 0;
        }
        for (int realIndex = getRealIndex(0); realIndex < childCount; realIndex++) {
            ViewGroup viewGroup2 = this.btnContainer;
            if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, realIndex)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxTextView)) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (appCompatTextView.isSelected()) {
                    sb.append(appCompatTextView.getText());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0 && StringsKt___StringsKt.last(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.isLandMode) {
                window.setLayout(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
                window.setGravity(8388613);
            } else {
                window.setLayout(-1, -2);
                window.setGravity(80);
            }
        }
    }

    public final void updateSubmitButtonState() {
        if (getContext() == null) {
            return;
        }
        if (!hasSelectedButton() && !hasOtherInput()) {
            DuxButton duxButton = this.btnSubmit;
            if (duxButton != null) {
                duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0624de));
            }
            DuxButton duxButton2 = this.btnSubmit;
            if (duxButton2 != null) {
                duxButton2.setAlpha(0.34f);
            }
            DuxButton duxButton3 = this.btnSubmit;
            if (duxButton3 != null) {
                duxButton3.setEnabled(false);
                return;
            }
            return;
        }
        DuxButton duxButton4 = this.btnSubmit;
        if (duxButton4 != null) {
            duxButton4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061d1c));
        }
        DuxButton duxButton5 = this.btnSubmit;
        if (duxButton5 != null) {
            duxButton5.setAlpha(1.0f);
        }
        DuxButton duxButton6 = this.btnSubmit;
        if (duxButton6 == null) {
            return;
        }
        duxButton6.setEnabled(true);
    }

    public final void setOnFeedbackSubmitted(Function0<Unit> function0) {
        this.onFeedbackSubmitted = function0;
    }

    private final int getRealIndex(int i) {
        if (!this.isLandMode) {
            return i + 3;
        }
        return i;
    }

    public final void mobFeedbackCLick(String str) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("button_name", str);
        eventMapBuilderNewBuilder.appendParam("chapter_index_click", this.chapterIndex);
        eventMapBuilderNewBuilder.appendParam("knowledge_index_click", this.knowledgeIndex);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_feedback_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "mobFeedbackCLick", "(Ljava/lang/String;)V", "0");
    }

    private final void initViews(View view) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        DuxTextView duxTextView;
        this.container = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxu);
        this.btnClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._152_res_0x7f0ab6c9);
        this.otherInputEdit = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hw_);
        this.editNumTip = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_j_res_0x7f0ab7cf);
        this.btnSubmit = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.blr);
        if (this.isLandMode) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n7z);
        } else {
            viewGroup = this.container;
        }
        this.btnContainer = viewGroup;
        Drawable drawable = null;
        if (this.isLandMode) {
            Resources resources = getResources();
            if (resources != null) {
                drawable = resources.getDrawable(R.drawable.__res_0x7f080a8c);
            }
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f = 20;
            gradientDrawable.setCornerRadii(new float[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060528));
            drawable = gradientDrawable;
        }
        ViewGroup viewGroup2 = this.container;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(drawable);
        }
        int i = 0;
        for (Object obj : ((AnonymousClass0507) ChapterKnowledgeConfigSettings.LIZ.getValue()).LIZ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            ViewGroup viewGroup3 = this.btnContainer;
            if (viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, getRealIndex(i))) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxTextView) && (duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                duxTextView.setText(str);
                duxTextView.setSelected(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 497));
            }
            i = i2;
        }
        EditText editText = this.otherInputEdit;
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0508
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 0 && i3 == 66) {
                        return true;
                    }
                    return false;
                }
            });
        }
        EditText editText2 = this.otherInputEdit;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.0506
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    this.a.updateSubmitButtonState();
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    int length;
                    if (charSequence != null) {
                        length = charSequence.length();
                    } else {
                        length = 0;
                    }
                    TextView textView = this.a.editNumTip;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(length);
                        sb.append("/200");
                        textView.setText(StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        setupListeners();
        mobFeedbackShow();
    }

    public final void mobFeedbackResult(String str, String str2) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("message", str);
        eventMapBuilderNewBuilder.appendParam("input_text", str2);
        eventMapBuilderNewBuilder.appendParam("chapter_index_click", this.chapterIndex);
        eventMapBuilderNewBuilder.appendParam("knowledge_index_click", this.knowledgeIndex);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_feedback_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment", "mobFeedbackResult", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isLandMode) {
            i = R.layout.__res_0x7f0d066a;
        } else {
            i = R.layout.__res_0x7f0d0669;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
