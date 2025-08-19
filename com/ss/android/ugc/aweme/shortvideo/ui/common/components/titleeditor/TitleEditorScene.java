package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.AbstractC759210TjY;
import X.C046T;
import X.C0GHI;
import X.C0TEC;
import X.C0TIG;
import X.C0TL1;
import X.C0TYL;
import X.C1373670lk2;
import X.C1386500m4j;
import X.C1473905j4;
import X.C1G59;
import X.C2268221DjV;
import X.C2311141FRt;
import X.C2317371Fga;
import X.C2335081GLv;
import X.C2347731GoS;
import X.C679090Qdc;
import X.C680150QfK;
import X.C680170QfM;
import X.C702220RZp;
import X.C739410Ssi;
import X.C757540Tgr;
import X.C757600Tgx;
import X.C758780Tir;
import X.C758790Tis;
import X.C758940Tj7;
import X.C759060TjJ;
import X.C759080TjL;
import X.C759090TjM;
import X.C759100TjN;
import X.C759110TjO;
import X.C759150TjS;
import X.C763440TqN;
import X.C763450TqO;
import X.C763460TqP;
import X.InterfaceC680210QfQ;
import X.InterfaceC748890TJc;
import X.InterfaceC759020TjF;
import X.InterfaceC759520Tk3;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AutoAddVegaHashTagSettings;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.PublishTitleTemplateExperiment;
import com.ss.android.ugc.aweme.serviceimpl.DefaultCreativePublishFlavorService;
import com.ss.android.ugc.aweme.serviceimpl.ICreativePublishFlavorService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.PublishSlidesNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.settings.EnableChangeVideoPublishTitleHint;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.expand.TitleMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.FloatableChild;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import com.ss.android.ugc.aweme.shortvideo.widget.VisibilityNotifyDmtTextView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.CustomVerticalCenterSpan;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixTitleEditorCrashSwitch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS110S0201000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class TitleEditorScene extends UIScene<C759080TjL, C758790Tis> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final C680150QfK b;
    public ViewGroup c;
    public TouchWatcherDmtEditText d;
    public HashTagMentionEditText e;
    public DuxTextView f;
    public DuxTextView g;
    public DuxTextView h;
    public ViewGroup i;
    public DmtTextView j;
    public DmtTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public FloatableChild f12614m;
    public VisibilityNotifyDmtTextView n;
    public View o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12615t;
    public final C759100TjN u;
    public final C759090TjM v;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0TjR] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws UnsupportedBranchException {
        int i;
        C2347731GoS c2347731GoS;
        Editable text;
        String str;
        int length;
        super.onActivityCreated(bundle);
        ViewGroup viewGroupLLJZIJLIL = LLJZIJLIL();
        Intrinsics.checkNotNullParameter(viewGroupLLJZIJLIL, "<this>");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroupLLJZIJLIL, new View.OnTouchListener() { // from class: X.0TjW
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        if (getUiStates().getState().LJFF) {
            LLJJL().setVisibility(0);
            LLJJL().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0TjH
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    int length2;
                    if (z && this.a.LLJJL().getVisibility() == 0) {
                        TitleEditorScene titleEditorScene = this.a;
                        titleEditorScene.s = true;
                        TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL = titleEditorScene.LLJJL();
                        Editable text2 = this.a.LLJJL().getText();
                        if (text2 != null) {
                            length2 = text2.length();
                        } else {
                            length2 = 0;
                        }
                        touchWatcherDmtEditTextLLJJL.setSelection(length2);
                    }
                    this.a.getUiActions().LJ.invoke(Boolean.valueOf(z));
                }
            });
            LLJJL().setCursorVisible(getUiStates().getState().LJIJI);
            LLJJL().setFilters((InputFilter[]) getUiStates().getState().LJIIIZ.toArray(new InputFilter[0]));
            LLJJL().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0TjP
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    boolean z;
                    boolean z2;
                    boolean z3 = true;
                    if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zHasFocus = this.a.LLJJL().hasFocus();
                    if (this.a.LLJJL().getSelectionEnd() == this.a.LLJJL().getSelectionStart()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Editable text2 = this.a.LLJJL().getText();
                    if (text2 == null || this.a.LLJJL().getSelectionEnd() != text2.length()) {
                        z3 = false;
                    }
                    if (z && zHasFocus && z2 && z3) {
                        this.a.getUiActions().LJFF.invoke();
                    }
                    return z;
                }
            });
            LLJJL().LIZIZ(new InterfaceC759520Tk3() { // from class: X.0Tj2
                @Override // X.InterfaceC759520Tk3
                public final void LIZ() {
                    this.LIZ.getUiActions().LJI.invoke();
                }
            });
        } else {
            LLJJL().setVisibility(8);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LLJJJIL().setFallbackLineSpacing(false);
        }
        LLJJJIL().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0TjV
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    this.a.s = false;
                }
            }
        });
        LLJJJIL().setCursorVisible(getUiStates().getState().LJIJI);
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL = LLJJJIL();
        hashTagMentionEditTextLLJJJIL.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(hashTagMentionEditTextLLJJJIL.getContext(), C2317371Fga.LJIJI.isChildrenMode() ? R.color.__res_0x7f0616ee : R.color.__res_0x7f0601f2));
        List<InputFilter> list = LLJJJIL().y;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        LLJJJIL().LJIIJJI(getUiStates().getState().LJIIJ);
        LLJJJIL().setOnExtraListListener(new C0TIG() { // from class: X.0Tit
            @Override // X.C0TIG
            public final void fp(List<TextExtraStruct> list2) {
                this.a.getUiActions().LJIIIIZZ.invoke(list2);
            }
        });
        LLJJJIL().LIZIZ(new InterfaceC759520Tk3() { // from class: X.0Tj3
            @Override // X.InterfaceC759520Tk3
            public final void LIZ() {
                this.LIZ.getUiActions().LJII.invoke();
            }
        });
        LLJJJIL().setOnContentChangedListener(new InterfaceC759020TjF() { // from class: X.0TjA
            @Override // X.InterfaceC759020TjF
            public final void onContentChanged() {
                this.LIZ.getUiActions().LJIIIZ.invoke(this.LIZ.LLJJJIL().getTextExtraStructListWithHashTag());
            }
        });
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL2 = LLJJJIL();
        C759150TjS c759150TjS = getUiStates().getState().LJIIIIZZ;
        if (c759150TjS != null) {
            C763450TqO.LIZIZ(hashTagMentionEditTextLLJJJIL2, c759150TjS.LIZ, c759150TjS.LIZIZ, Boolean.valueOf(c759150TjS.LIZJ), hashTagMentionEditTextLLJJJIL2.getSelectionStart(), true);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LLJJJIL(), new View.OnTouchListener() { // from class: X.04A4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (view instanceof EditText) {
                    TextView textView = (TextView) view;
                    if (textView.getLayout() != null && textView.getLayout().getHeight() > textView.getHeight()) {
                        textView.getParent().requestDisallowInterceptTouchEvent(true);
                        if ((motionEvent.getAction() & 255) == 1 || (motionEvent.getAction() & 255) == 3) {
                            textView.getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
                return false;
            }
        });
        LLJJJIL().setAtDuetColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LLJJJIL().getContext(), R.color.__res_0x7f0601f2));
        LLLIIIIL().setVisibility(getUiStates().getState().LJIIL ? 0 : 8);
        C1373670lk2.LJ(LLLIIIIL(), LivePhotoEditExperiments.DEFAULT, new ALambdaS849S0100000_18(this, 230));
        LLLFF().setVisibility(getUiStates().getState().LJIILIIL ? 0 : 8);
        C1373670lk2.LJ(LLLFF(), LivePhotoEditExperiments.DEFAULT, new ALambdaS849S0100000_18(this, 227));
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            duxTextView.setVisibility((getUiStates().getState().LJIILJJIL && getUiStates().getState().LJJIJIIJI && ((Boolean) PublishTitleTemplateExperiment.LIZ.getValue()).booleanValue()) ? 0 : 8);
            C1473905j4.LIZIZ(duxTextView);
            if (duxTextView.getVisibility() == 0) {
                TitleMobUtils.LJ(LLL().a);
            }
            C1373670lk2.LJ(duxTextView, LivePhotoEditExperiments.DEFAULT, new ALambdaS849S0100000_18(this, 228));
        }
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextViewLLLII = LLLII();
        if (getUiStates().getState().LJIJ) {
            CreativeMonitorExperiment.LJII("expand_title_edit_show", new ALambdaS902S0100000_18(this, 325));
            i = 0;
        } else {
            i = 8;
        }
        visibilityNotifyDmtTextViewLLLII.setVisibility(i);
        LLLILZ();
        C1373670lk2.LJ(LLLII(), LivePhotoEditExperiments.DEFAULT, new ALambdaS849S0100000_18(this, 229));
        C759110TjO c759110TjO = getUiStates().getState().LJII;
        if (!TextUtils.isEmpty(c759110TjO != null ? c759110TjO.LIZ : null)) {
            VisibilityNotifyDmtTextView visibilityNotifyDmtTextViewLLLII2 = LLLII();
            C759110TjO c759110TjO2 = getUiStates().getState().LJII;
            visibilityNotifyDmtTextViewLLLII2.setText(c759110TjO2 != null ? c759110TjO2.LIZ : null);
        }
        FloatableChild floatableChildLLJLLL = LLJLLL();
        ViewGroup.LayoutParams layoutParams = LLJLLL().getLayoutParams();
        if (layoutParams != null) {
            if (getUiStates().getState().LIZLLL != 0) {
                layoutParams.height = getUiStates().getState().LIZLLL;
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(floatableChildLLJLLL, layoutParams);
        FloatManager floatManagerLLJLLIL = LLJLLIL();
        FloatableChild floatableChild = LLJLLL();
        Lazy lazy = PublishNewPreviewStyleExperiment.LIZ;
        if (!PublishNewPreviewStyleExperiment.LIZ(LLL().a) && !LLL().a.getUseNewSlidesCover()) {
            C0TEC.LIZ(LLL().a);
            c2347731GoS = new C2347731GoS();
        } else {
            ImagePublishBigCoverContainer.F.getClass();
            Interpolator interpolator = ImagePublishBigCoverContainer.H;
            c2347731GoS = new C2347731GoS(300L, 300L, 400L, interpolator, interpolator, ImagePublishBigCoverContainer.I);
        }
        ?? r10 = new AbstractC759210TjY() { // from class: X.0TjR
            @Override // X.InterfaceC2347751GoU
            public final void LIZ() {
                Lazy lazy2 = TmpPublishBugfixTitleEditorCrashSwitch.LIZ;
                if (((Boolean) TmpPublishBugfixTitleEditorCrashSwitch.LIZ.getValue()).booleanValue() && this.LIZ.getActivity() == null) {
                    return;
                }
                this.LIZ.LLLILZ();
                this.LIZ.getClass();
                this.LIZ.getUiActions().LJIIJ.invoke();
                this.LIZ.LLLILZJ(true);
            }

            @Override // X.InterfaceC2347751GoU
            public final void LIZIZ() {
                if (this.LIZ.getActivity() == null) {
                    return;
                }
                this.LIZ.LLLILZ();
                this.LIZ.getClass();
                this.LIZ.getUiActions().LJIIJ.invoke();
                this.LIZ.LLLILZJ(false);
            }
        };
        floatManagerLLJLLIL.getClass();
        Intrinsics.checkNotNullParameter(floatableChild, "floatableChild");
        C046T c046t = floatManagerLLJLLIL.b;
        if (c046t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatableContainer");
            c046t = null;
        }
        c046t.getClass();
        floatableChild.getClass();
        if (floatableChild.b == null) {
            floatableChild.b = c046t;
            c046t.a.put(floatableChild, new FloatableFloatGroup(floatableChild, c046t, c2347731GoS, r10));
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            int paddingLeft = LLLFF().getPaddingLeft() / 2;
            int paddingRight = LLLFF().getPaddingRight() / 2;
            int compoundDrawablePadding = LLLFF().getCompoundDrawablePadding() / 3;
            LLLFF().setPadding(paddingLeft, 0, paddingRight, 0);
            LLLIIIIL().setPadding(paddingLeft, 0, paddingRight, 0);
            LLLFF().setCompoundDrawablePadding(compoundDrawablePadding);
            LLLIIIIL().setCompoundDrawablePadding(compoundDrawablePadding);
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C757600Tgx.LIZJ(activityRequireActivity, LLJLIL(), LLLIIIIL(), LLLFF(), LLLII());
        if (PublishSelectedCoverOptExperiment.LIZJ()) {
            float f = 16;
            LLJZIJLIL().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        C759060TjJ c759060TjJ = getUiStates().getState().LIZ;
        if (c759060TjJ.LIZ != null) {
            LLJJJIL().setCreationId(c759060TjJ.LIZ);
        }
        if (c759060TjJ.LIZIZ != null) {
            LLJJJIL().setVideoType(c759060TjJ.LIZIZ.intValue());
        }
        LLJJL().setText(c759060TjJ.LIZJ);
        LLJJJIL().setText(c759060TjJ.LIZLLL);
        LLJJJIL().setHint(c759060TjJ.LJ);
        String str2 = c759060TjJ.LIZLLL;
        Activity activity = getActivity();
        if (activity != null) {
            if (str2 == null || str2.length() == 0) {
                length = 0;
            } else {
                length = str2.length();
            }
            Resources resources = activity.getResources();
            SpannableString spannableString = new SpannableString(resources != null ? resources.getString(R.string.__res_0x7f1126e3, String.valueOf(Math.min(length, getUiStates().getState().LJIIJJI)), String.valueOf(getUiStates().getState().LJIIJJI)) : null);
            DuxTextView duxTextView2 = this.g;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContentCount");
                duxTextView2 = null;
            }
            duxTextView2.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && LLLIILIL()) {
            TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL = LLJJL();
            if (touchWatcherDmtEditTextLLJJL != null) {
                touchWatcherDmtEditTextLLJJL.setMaxLines(2);
            }
            TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL2 = LLJJL();
            if (touchWatcherDmtEditTextLLJJL2 != null) {
                touchWatcherDmtEditTextLLJJL2.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            C679090Qdc.LIZJ(LLJJJIL(), 0, 0, 0, 0);
            float f2 = 16;
            LLJZIJLIL().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            Editable text2 = LLJJL().getText();
            if (text2 != null && text2.length() != 0) {
                if (!((InterfaceC748890TJc) this.b.getValue(this, w[0])).wh1()) {
                    LLJLIL().setVisibility(8);
                }
                TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL3 = LLJJL();
                if (touchWatcherDmtEditTextLLJJL3 != null) {
                    touchWatcherDmtEditTextLLJJL3.setVisibility(0);
                }
            } else {
                TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL4 = LLJJL();
                if (touchWatcherDmtEditTextLLJJL4 != null) {
                    touchWatcherDmtEditTextLLJJL4.setVisibility(8);
                }
            }
        }
        if (PublishSlidesNewPreviewStyleExperiment.getValue() && getUiStates().getState().LJJIZ && getUiStates().getState().LJJIL) {
            TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL5 = LLJJL();
            if (touchWatcherDmtEditTextLLJJL5 != null) {
                touchWatcherDmtEditTextLLJJL5.setVisibility(0);
            }
            LLJLIL().setVisibility(0);
        }
        if (c759060TjJ.LJFF && (str = c759060TjJ.LJI) != null && str.length() > 0) {
            LLJJJIL().setFixLengthInFront(c759060TjJ.LJI.length());
        }
        LLJJJIL().setAVTextExtraList(c759060TjJ.LJII);
        for (TextExtraStruct textExtraStruct : c759060TjJ.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(textExtraStruct.getHashTagName());
            String strRelease = StringBuilderCache.release(sb);
            int length2 = strRelease.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length2) {
                boolean z2 = Intrinsics.compare((int) strRelease.charAt(!z ? i2 : length2), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String string = strRelease.subSequence(i2, length2 + 1).toString();
            if (!C763440TqN.LIZ(string)) {
                LLJJJIL().LIZJ(C758780Tir.LIZ(textExtraStruct), string);
            }
        }
        if (!c759060TjJ.LJIIIIZZ.isEmpty()) {
            ((HashMap) LLJJJIL().f12635t).clear();
            for (AVChallenge aVChallenge : c759060TjJ.LJIIIIZZ) {
                String strValueOf = String.valueOf(LLJJJIL().getText());
                String lowerCase = strValueOf.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(aVChallenge.getChallengeName());
                sb2.append(' ');
                if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
                    HashTagMentionEditText hashTagMentionEditTextLLJJJIL3 = LLJJJIL();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('#');
                    sb3.append(aVChallenge.getChallengeName());
                    hashTagMentionEditTextLLJJJIL3.LIZJ(aVChallenge, StringBuilderCache.release(sb3));
                    C757540Tgr c757540TgrLIZ = C0TYL.LIZ(strValueOf, aVChallenge.getChallengeName());
                    if (c757540TgrLIZ.LIZIZ <= getUiStates().getState().LJIIJJI && (text = LLJJJIL().getText()) != null) {
                        text.insert(c757540TgrLIZ.LIZ, c757540TgrLIZ.LIZJ);
                    }
                    LLJJJIL().LJIIZILJ(true);
                }
            }
        }
        Iterator<AVChallenge> it = c759060TjJ.LJIIIZ.iterator();
        while (it.hasNext()) {
            List<TaskMentionedUser> listLIZIZ = C702220RZp.LIZIZ(it.next());
            if (listLIZIZ == null) {
                listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            for (TaskMentionedUser taskMentionedUser : listLIZIZ) {
                if (!LLJJJIL().LJI(taskMentionedUser.getUserId())) {
                    C763450TqO.LIZ(LLJJJIL(), new C763460TqP(0, taskMentionedUser.getNickname(), taskMentionedUser.getUserId(), taskMentionedUser.getSecUid(), 0));
                }
            }
        }
        for (User user : c759060TjJ.LJIIJ) {
            C763450TqO.LIZ(LLJJJIL(), new C763460TqP(0, user.getNickname(), user.getUid(), user.getSecUid(), user.getFollowStatus()));
        }
        for (C739410Ssi c739410Ssi : c759060TjJ.LJIIJJI) {
            C763450TqO.LIZ(LLJJJIL(), new C763460TqP(0, c739410Ssi.LIZ.getNickname(), c739410Ssi.LIZ.getUid(), c739410Ssi.LIZ.getSecUid(), c739410Ssi.LIZ.getFollowStatus()));
        }
        LLJJJIL().LJIIZILJ(true);
        if (AutoAddVegaHashTagSettings.LIZ()) {
            PublishData publishData = LLL().a;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    final CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                    String strLJJJJ = CreationReviewerExtKt.LJJJJ(creationData);
                    if (strLJJJJ != null && StringExtKt.isNotNullOrEmpty(strLJJJJ)) {
                        IExternalService.Companion companion = IExternalService.Companion;
                        List<String> listObserveVegaHashTagLoad = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).vegaCacheManager().observeVegaHashTagLoad(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getSDKShareClientKey(creationData), this, strLJJJJ, new IVegaCacheManager.LazyVegaHashTagNotifier() { // from class: X.0TjU
                            @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager.LazyVegaHashTagNotifier
                            public final void onVegaHashTagLoaded(List<String> hashTagList) {
                                Intrinsics.checkNotNullParameter(hashTagList, "hashTagList");
                                TitleEditorScene.LLJJIJIIJIL(creationData, this, hashTagList);
                            }
                        });
                        if (listObserveVegaHashTagLoad != null) {
                            LLJJIJIIJIL(creationData, this, listObserveVegaHashTagLoad);
                        }
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        C0TL1 c0tl1 = getUiStates().getState().LIZIZ;
        if (c0tl1.LIZ != null) {
            LLJJL().onRestoreInstanceState(c0tl1.LIZ);
        }
        if (c0tl1.LIZIZ != null) {
            LLJJJIL().onRestoreInstanceState(c0tl1.LIZIZ);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJIJI);
            }
        }, null, new ALambdaS902S0100000_18(this, 317), 2, null);
        Lazy lazy2 = PublishNewPreviewStyleExperiment.LIZ;
        if ((!PublishNewPreviewStyleExperiment.LIZ(LLL().a) && !LLL().a.getUseNewSlidesCover()) || !PublishNewPreviewOptimizeExperiment.LIZ()) {
            if (!PublishNewPreviewStyleExperiment.LIZ(LLL().a) && !LLL().a.getUseNewSlidesCover()) {
                C0TEC.LIZ(LLL().a);
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$7
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C759080TjL) obj).LJIILL);
                    }
                }, null, new ALambdaS902S0100000_18(this, 324), 2, null);
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$9
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C759080TjL) obj).LJIILLIIL);
                    }
                }, null, new ALambdaS902S0100000_18(this, 307), 2, null);
                if (ImagePublishOptimizeUIExperiment.LIZ() && getUiStates().getState().LJJIJIIJI) {
                    UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$11
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Boolean.valueOf(((C759080TjL) obj).LJIIZILJ);
                        }
                    }, null, new ALambdaS902S0100000_18(this, 308), 2, null);
                }
            } else {
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C759080TjL) obj).LJIILL);
                    }
                }, null, new ALambdaS902S0100000_18(this, 322), 2, null);
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$5
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C759080TjL) obj).LJIILLIIL);
                    }
                }, null, new ALambdaS902S0100000_18(this, 323), 2, null);
            }
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJJIIJZLJL;
            }
        }, null, new ALambdaS902S0100000_18(this, 309), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 310), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJJIIZI;
            }
        }, null, new ALambdaS902S0100000_18(this, 311), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJIJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 312), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJJIIJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 313), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 314), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C759080TjL) obj).LJJIIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 315), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C759080TjL) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 316), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJJIJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 318), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C759080TjL) obj).LJJIJIIJIL);
            }
        }, null, new ALambdaS902S0100000_18(this, 319), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJJIJL);
            }
        }, null, new ALambdaS902S0100000_18(this, 320), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene$initEvents$35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C759080TjL) obj).LJJIJLIJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 321), 2, null);
    }

    public final HashTagMentionEditText LLJJJIL() {
        HashTagMentionEditText hashTagMentionEditText = this.e;
        if (hashTagMentionEditText != null) {
            return hashTagMentionEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("edtContentEditor");
        return null;
    }

    public final TouchWatcherDmtEditText LLJJL() {
        TouchWatcherDmtEditText touchWatcherDmtEditText = this.d;
        if (touchWatcherDmtEditText != null) {
            return touchWatcherDmtEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("edtTitleEditor");
        return null;
    }

    public final ViewGroup LLJLIL() {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extraButtonsLayout");
        return null;
    }

    public final FloatManager LLJLLIL() {
        return (FloatManager) this.p.getValue(this, w[1]);
    }

    public final FloatableChild LLJLLL() {
        FloatableChild floatableChild = this.f12614m;
        if (floatableChild != null) {
            return floatableChild;
        }
        Intrinsics.throwUninitializedPropertyAccessException("floatableEditorContainer");
        return null;
    }

    public final ViewGroup LLJZIJLIL() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("llEditorContainer");
        return null;
    }

    public final PublishPageParams LLL() {
        return (PublishPageParams) this.r.getValue(this, w[3]);
    }

    public final DmtTextView LLLFF() {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvAtFriends");
        return null;
    }

    public final VisibilityNotifyDmtTextView LLLII() {
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextView = this.n;
        if (visibilityNotifyDmtTextView != null) {
            return visibilityNotifyDmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvExpandButton");
        return null;
    }

    public final DmtTextView LLLIIIIL() {
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvHashTagBtn");
        return null;
    }

    public final DuxTextView LLLIIL() {
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvImageGroupContentCount");
        return null;
    }

    public final boolean LLLIILIL() {
        if (!getUiStates().getState().LJIJJ && !getUiStates().getState().LJIJJLI) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        Lazy lazy = PublishNewPreviewStyleExperiment.LIZ;
        if (PublishNewPreviewStyleExperiment.LIZ(LLL().a)) {
            hideKeyboard();
        }
        super.onPause();
    }

    public final C2335081GLv LLJJJ() {
        return new C2335081GLv(0, getUiStates().getState().LIZJ + getUiStates().getState().LJIL, LLJLLIL().getClippedWidth(), getUiStates().getState().LJ);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        FloatManager floatManagerLLJLLIL = LLJLLIL();
        FloatableChild floatableChild = LLJLLL();
        floatManagerLLJLLIL.getClass();
        Intrinsics.checkNotNullParameter(floatableChild, "floatableChild");
        C046T c046t = floatManagerLLJLLIL.b;
        if (c046t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatableContainer");
            c046t = null;
        }
        c046t.getClass();
        floatableChild.getClass();
        if (Intrinsics.areEqual(floatableChild.b, c046t)) {
            floatableChild.b = null;
            FloatableFloatGroup floatableFloatGroupRemove = c046t.a.remove(floatableChild);
            if (floatableFloatGroupRemove != null) {
                floatableFloatGroupRemove.LIZLLL();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TitleEditorScene.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TitleEditorScene.class, "floatManager", "getFloatManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/floatmanager/FloatManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TitleEditorScene.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TitleEditorScene.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl4);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final C2335081GLv LLJJIJIL() {
        int clippedWidth = LLJLLIL().getClippedWidth();
        int clippedHeight = LLJLLIL().getClippedHeight();
        int i = getUiStates().getState().LIZJ;
        int i2 = ((C758940Tj7) this.q.getValue(this, w[2])).LIZJ;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleEditorScene [calcFloatingEditorArea]: containerHeight = ");
        sb.append(clippedHeight);
        sb.append(" actionBarHeight = ");
        sb.append(i);
        sb.append(" keyboardHeight = ");
        sb.append(i2);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return new C2335081GLv(0, getUiStates().getState().LJIL + i, clippedWidth, ((clippedHeight - i) - i2) - getUiStates().getState().LJIL);
    }

    public final void hideKeyboard() {
        InputMethodManager inputMethodManager;
        Activity activity = getActivity();
        Object systemService = null;
        if (activity != null) {
            systemService = activity.getSystemService("input_method");
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.hideSoftInputFromWindow(LLJZIJLIL().getWindowToken(), 0);
            getUiActions().LJIIJJI.invoke(Integer.valueOf(((C758940Tj7) this.q.getValue(this, w[2])).LIZJ));
        }
    }

    public final void LLLILZ() {
        String str;
        int iIntValue;
        int iIntValue2;
        Rect rect;
        Rect rect2;
        Integer num;
        Integer num2;
        String str2;
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextViewLLLII = LLLII();
        C759110TjO c759110TjO = getUiStates().getState().LJII;
        String str3 = "";
        if (c759110TjO == null || (str = c759110TjO.LIZ) == null) {
            str = "";
        }
        C759110TjO c759110TjO2 = getUiStates().getState().LJII;
        if (c759110TjO2 != null && (str2 = c759110TjO2.LIZIZ) != null) {
            str3 = str2;
        }
        C759110TjO c759110TjO3 = getUiStates().getState().LJII;
        if (c759110TjO3 != null && (num2 = c759110TjO3.LIZJ) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f08064d;
        }
        C759110TjO c759110TjO4 = getUiStates().getState().LJII;
        if (c759110TjO4 != null && (num = c759110TjO4.LIZLLL) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = R.drawable.__res_0x7f08064f;
        }
        C759110TjO c759110TjO5 = getUiStates().getState().LJII;
        if (c759110TjO5 == null || (rect = c759110TjO5.LJ) == null) {
            rect = new Rect();
        }
        C759110TjO c759110TjO6 = getUiStates().getState().LJII;
        if (c759110TjO6 == null || (rect2 = c759110TjO6.LJFF) == null) {
            rect2 = new Rect();
        }
        if (!LLJLLL().LIZIZ() && getUiStates().getState().LJJIII != TitleEditorState.EXPAND) {
            if (str.length() == 0) {
                visibilityNotifyDmtTextViewLLLII.setText((CharSequence) null);
                visibilityNotifyDmtTextViewLLLII.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
            } else {
                visibilityNotifyDmtTextViewLLLII.setText(str);
                visibilityNotifyDmtTextViewLLLII.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            }
            visibilityNotifyDmtTextViewLLLII.setContentDescription(getString(R.string.__res_0x7f112c7b));
            visibilityNotifyDmtTextViewLLLII.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, 0, 0);
            C1473905j4.LIZ(visibilityNotifyDmtTextViewLLLII, getString(R.string.__res_0x7f112c7d));
            return;
        }
        if (str3.length() == 0) {
            visibilityNotifyDmtTextViewLLLII.setText((CharSequence) null);
            visibilityNotifyDmtTextViewLLLII.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
        } else {
            visibilityNotifyDmtTextViewLLLII.setText(str3);
            visibilityNotifyDmtTextViewLLLII.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        visibilityNotifyDmtTextViewLLLII.setContentDescription(getString(R.string.__res_0x7f116371));
        visibilityNotifyDmtTextViewLLLII.setCompoundDrawablesWithIntrinsicBounds(iIntValue2, 0, 0, 0);
        C1473905j4.LIZ(visibilityNotifyDmtTextViewLLLII, getString(R.string.__res_0x7f112c7e));
    }

    public final void LLLILZLLLI() {
        View viewInflate;
        String string = getString(R.string.__res_0x7f118c97);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (getUiStates().getState().LJJII && StringExtKt.isNotNullOrEmpty(string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(" * ");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CustomVerticalCenterSpan(LLJJL().getContext(), 15, R.color.__res_0x7f0611e8), StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "*", 0, false, 6, (Object) null), spannableString.length(), 33);
            LLJJL().setHint(spannableString);
        } else {
            LLJJL().setHint(string);
        }
        if (getUiStates().getState().LJJIJIL) {
            LLJJL().setVisibility(0);
            if (!((InterfaceC748890TJc) this.b.getValue(this, w[0])).wh1()) {
                LLJLIL().setVisibility(8);
            }
            getUiActions().LJIILIIL.invoke();
        } else {
            Editable text = LLJJL().getText();
            if (text != null && text.length() != 0) {
                LLJJL().setVisibility(0);
                if (!((InterfaceC748890TJc) this.b.getValue(this, w[0])).wh1()) {
                    LLJLIL().setVisibility(8);
                }
            } else {
                LLJJL().setVisibility(8);
                LLJLIL().setVisibility(0);
                if (this.s) {
                    this.s = false;
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (getUiStates().getState().LJJI) {
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitleCount");
            }
        }
        if (getUiStates().getState().LJJII && this.o == null) {
            ViewStub viewStub = (ViewStub) findViewById(R.id._0oh_res_0x7f0aadad);
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4s3_res_0x7f0ac7a9);
            }
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    public TitleEditorScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC748890TJc.class);
        this.p = C680170QfM.LIZ(diContainer, FloatManager.class);
        this.q = C680170QfM.LIZ(diContainer, C758940Tj7.class);
        this.r = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.f12615t = true;
        this.u = new C759100TjN(this);
        this.v = new C759090TjM(this);
    }

    public final void LLLILZJ(boolean z) {
        TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL;
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && LLLIILIL()) {
            if (z) {
                ViewGroup viewGroupLLJLIL = LLJLIL();
                if (viewGroupLLJLIL != null) {
                    viewGroupLLJLIL.setVisibility(0);
                }
                if (getUiStates().getState().LJJIFFI) {
                    DuxTextView duxTextView = this.f;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(0);
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("tvTitleCount");
                    }
                }
                DuxTextView duxTextView2 = this.g;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(0);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("tvContentCount");
                }
                if (getUiStates().getState().LJI && (touchWatcherDmtEditTextLLJJL = LLJJL()) != null) {
                    touchWatcherDmtEditTextLLJJL.setVisibility(0);
                }
                if (((Boolean) EnableChangeVideoPublishTitleHint.LIZ.getValue()).booleanValue()) {
                    TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL2 = LLJJL();
                    if (touchWatcherDmtEditTextLLJJL2 != null) {
                        touchWatcherDmtEditTextLLJJL2.setHint(getString(R.string.__res_0x7f118c97));
                        return;
                    }
                    return;
                }
                TouchWatcherDmtEditText touchWatcherDmtEditTextLLJJL3 = LLJJL();
                if (touchWatcherDmtEditTextLLJJL3 == null) {
                    return;
                }
                touchWatcherDmtEditTextLLJJL3.setHint(getString(R.string.__res_0x7f118ca0));
                return;
            }
            if (!getUiStates().getState().LJJI) {
                DuxTextView duxTextView3 = this.f;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(8);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitleCount");
                }
            }
            DuxTextView duxTextView4 = this.g;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("tvContentCount");
            }
            LLLILZLLLI();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ICreativePublishFlavorService iCreativePublishFlavorServiceLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.i_v_res_0x7f0a3fc7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        FloatableChild floatableChild = (FloatableChild) viewRequireViewById;
        Intrinsics.checkNotNullParameter(floatableChild, "<set-?>");
        this.f12614m = floatableChild;
        View viewRequireViewById2 = requireViewById(R.id.phl);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.c = viewGroup;
        View viewRequireViewById3 = requireViewById(R.id.hyj);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        TouchWatcherDmtEditText touchWatcherDmtEditText = (TouchWatcherDmtEditText) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(touchWatcherDmtEditText, "<set-?>");
        this.d = touchWatcherDmtEditText;
        View viewRequireViewById4 = requireViewById(R.id.hja);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        HashTagMentionEditText hashTagMentionEditText = (HashTagMentionEditText) viewRequireViewById4;
        Intrinsics.checkNotNullParameter(hashTagMentionEditText, "<set-?>");
        this.e = hashTagMentionEditText;
        View viewRequireViewById5 = requireViewById(R.id.n_8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewRequireViewById5;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.i = viewGroup2;
        View viewRequireViewById6 = requireViewById(R.id.a55);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewRequireViewById6;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.j = dmtTextView;
        View viewRequireViewById7 = requireViewById(R.id.a53);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewRequireViewById7;
        Intrinsics.checkNotNullParameter(dmtTextView2, "<set-?>");
        this.k = dmtTextView2;
        this.l = (DuxTextView) findViewById(R.id.ij);
        View viewRequireViewById8 = requireViewById(R.id.h2g);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        VisibilityNotifyDmtTextView visibilityNotifyDmtTextView = (VisibilityNotifyDmtTextView) viewRequireViewById8;
        Intrinsics.checkNotNullParameter(visibilityNotifyDmtTextView, "<set-?>");
        this.n = visibilityNotifyDmtTextView;
        View viewRequireViewById9 = requireViewById(R.id._3fl_res_0x7f0abf39);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewRequireViewById9;
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.f = duxTextView;
        View viewRequireViewById10 = requireViewById(R.id._100_res_0x7f0ab5ff);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewRequireViewById10;
        Intrinsics.checkNotNullParameter(duxTextView2, "<set-?>");
        this.g = duxTextView2;
        View viewRequireViewById11 = requireViewById(R.id._2go_res_0x7f0ab915);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        DuxTextView duxTextView3 = (DuxTextView) viewRequireViewById11;
        Intrinsics.checkNotNullParameter(duxTextView3, "<set-?>");
        this.h = duxTextView3;
        LLJJL().addTextChangedListener(this.u);
        C759100TjN c759100TjN = this.u;
        if (c759100TjN != null) {
            c759100TjN.onTextChanged(LLJJL().getText(), 0, 0, 0);
        }
        LLJJJIL().addTextChangedListener(this.v);
        C759090TjM c759090TjM = this.v;
        if (c759090TjM != null) {
            c759090TjM.onTextChanged(LLJJJIL().getText(), 0, 0, 0);
        }
        if (FixCameraPerformanceStatistic.LIZ()) {
            LLJJL().addTextChangedListener(C2311141FRt.LIZLLL("publish_title_text", "text-changed", "after-text-changed", null, new ALambdaS849S0100000_18(this, 231)));
            LLJJJIL().addTextChangedListener(C2311141FRt.LIZLLL("publish_content_text", "text-changed", "after-text-changed", null, new ALambdaS849S0100000_18(this, 232)));
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICreativePublishFlavorService.class, false);
        if (serviceFromMap != null) {
            iCreativePublishFlavorServiceLIZJ = (ICreativePublishFlavorService) serviceFromMap;
        } else {
            iCreativePublishFlavorServiceLIZJ = DefaultCreativePublishFlavorService.LIZJ();
        }
        if (iCreativePublishFlavorServiceLIZJ != null) {
            iCreativePublishFlavorServiceLIZJ.LIZIZ();
        }
    }

    public static final void LLJJIJIIJIL(CreationData creationData, TitleEditorScene titleEditorScene, List<String> list) {
        if (!creationData.getShareModel().getHasAddHashTagForSpecificPublish() && !creationData.fromDraft()) {
            creationData.getShareModel().setHasAddHashTagForSpecificPublish(true);
            if (list.isEmpty()) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C757540Tgr c757540TgrLIZ = C0TYL.LIZ(String.valueOf(titleEditorScene.LLJJJIL().getText()), (String) it.next());
                Editable text = titleEditorScene.LLJJJIL().getText();
                if (text != null) {
                    int i = c757540TgrLIZ.LIZ;
                    text.replace(i, i, c757540TgrLIZ.LIZJ);
                }
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_title_editor");
        if (C1386500m4j.LIZ(iLIZ, "TitleEditorScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "TitleEditorScene", new ALambdaS110S0201000_18(iLIZ, inflater, container, 2));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
