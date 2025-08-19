package com.ss.android.ugc.aweme.tag.widget.panel;

import X.C0XNL;
import X.C1375690lnI;
import X.C1396610mL2;
import X.C1396660mL7;
import X.C1473905j4;
import X.C1919460zwL;
import X.C1920900zyf;
import X.C1G4E;
import X.C1G4H;
import X.C1G4J;
import X.C2311471FTa;
import X.C567970M9g;
import X.C743150Syk;
import Y.AConsumerS137S0100000_50;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CustomTagLengthLimit;
import com.ss.android.ugc.aweme.setting.TagMaxCountForImage;
import com.ss.android.ugc.aweme.setting.TagMaxCountForPerImage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.PoiTagInteractionStickerStruct;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.UserTagInteractionStickerStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TagStickerPanel extends FrameLayout implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int o = 0;
    public final TagStickerController a;
    public final C743150Syk b;
    public final Function1<TagInteractionStickerStruct, Unit> c;
    public Map<Integer, View> d;
    public final Lazy e;
    public final TagStickerPanel f;
    public final C2311471FTa g;
    public int h;
    public final CompositeDisposable i;
    public C1375690lnI j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12887m;
    public C1G4E n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final C1920900zyf getConfigHelper() {
        return (C1920900zyf) this.k.getValue();
    }

    public final C1G4H getTagViewPagerHelper() {
        return (C1G4H) this.e.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
    }

    public final void LJI() {
        LIZ(R.id.s3l).setVisibility(0);
        LIZ(R.id.fj7).setVisibility(8);
        this.a.LJJ();
    }

    public final void onDragEvent(IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event) {
        if (iInfoStickerDragCloseView$Event == IInfoStickerDragCloseView$Event.CLOSE) {
            this.a.LJJI();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, TagStickerPanel.class.getName());
            LIZIZ(this, view);
        }
    }

    public final View LIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pa.TagStickerPanel", "com_ss_android_ugc_aweme_tag_widget_panel_TagStickerPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(String keyword, String enterType) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        ((ViewPager) LIZ(R.id.s3l)).setCurrentItem(4, false);
        LJII(keyword, enterType);
    }

    public final AnimatorSet LIZLLL(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZ(R.id.ly9), "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LIZ(R.id.ly9), "scaleY", f, f2);
        animatorSet.setDuration(300L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        return animatorSet;
    }

    public final void LJII(String keyword, String enterType) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        LIZLLL(0.0f, 1.0f);
        LIZ(R.id.s3l).setVisibility(4);
        LIZ(R.id.fj7).setVisibility(0);
        TagStickerController tagStickerController = this.a;
        EditText et = (EditText) LIZ(R.id.zxw);
        tagStickerController.getClass();
        Intrinsics.checkNotNullParameter(et, "et");
        int iMin = Math.min(CustomTagLengthLimit.get(), keyword.length());
        String strSubstring = keyword.substring(0, iMin);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        et.setText(strSubstring);
        et.setSelection(iMin);
        et.requestFocus();
        Object systemService = tagStickerController.r.getSystemService("input_method");
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        if (systemService instanceof InputMethodManager) {
            ((InputMethodManager) systemService).showSoftInput(et, 1);
        }
        this.l = enterType;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel.LIZIZ(com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel, android.view.View):void");
    }

    public final void LJ(String str, boolean z, boolean z2) {
        String str2;
        if (z) {
            if (z2) {
                str2 = "tag_history";
            } else {
                str2 = "tag_custom";
            }
            if (this.a.LJIJJ() < TagMaxCountForImage.get() && this.a.LJIIZILJ() <= TagMaxCountForPerImage.get()) {
                TagStickerController tagStickerController = this.a;
                C1G4J.LIZJ("custom", str2, tagStickerController.f12886t, tagStickerController.LJIJI(), str, this.a.LJIJ(), -1);
            }
            Function1<TagInteractionStickerStruct, Unit> function1 = this.c;
            TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
            tagInteractionStickerStruct.customTag = new CustomTagInteractionStickerStruct(str);
            tagInteractionStickerStruct.title = str;
            tagInteractionStickerStruct.orientation = 0;
            tagInteractionStickerStruct.type = 1;
            function1.invoke(tagInteractionStickerStruct);
            this.a.LJJI();
            return;
        }
        LIZJ(null, null, null);
    }

    public final void LIZJ(PoiStruct poiStruct, C1396610mL2 c1396610mL2, C1396660mL7 c1396660mL7) {
        String strLIZJ;
        String strLIZJ2;
        String strLJ;
        String str;
        String strLIZLLL;
        String strLIZIZ;
        String strLIZLLL2;
        int i = ((C1919460zwL) ((ArrayList) getConfigHelper().LIZ).get(this.h)).LIZ - 1;
        int iLIZLLL = 0;
        String strLJFF = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create productItem: ");
                    sb.append(c1396610mL2);
                    sb.append(", schema: ");
                    if (c1396610mL2 != null) {
                        strLIZLLL = c1396610mL2.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    sb.append(strLIZLLL);
                    StringBuilderCache.release(sb);
                    Function1<TagInteractionStickerStruct, Unit> function1 = this.c;
                    TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
                    if (c1396610mL2 != null) {
                        strLIZIZ = c1396610mL2.LIZIZ();
                        strLIZLLL2 = c1396610mL2.LIZLLL();
                    } else {
                        strLIZIZ = null;
                        strLIZLLL2 = null;
                    }
                    tagInteractionStickerStruct.productTag = new ProductTagInteractionStickerStruct(strLIZIZ, strLIZLLL2);
                    if (c1396610mL2 != null) {
                        strLJFF = c1396610mL2.LJ();
                    }
                    tagInteractionStickerStruct.title = strLJFF;
                    tagInteractionStickerStruct.type = 4;
                    tagInteractionStickerStruct.orientation = 0;
                    function1.invoke(tagInteractionStickerStruct);
                }
            } else {
                Function1<TagInteractionStickerStruct, Unit> function12 = this.c;
                TagInteractionStickerStruct tagInteractionStickerStruct2 = new TagInteractionStickerStruct();
                if (poiStruct != null) {
                    str = poiStruct.poiId;
                } else {
                    str = null;
                }
                tagInteractionStickerStruct2.poiTag = new PoiTagInteractionStickerStruct(str);
                if (poiStruct != null) {
                    strLJFF = poiStruct.poiName;
                }
                tagInteractionStickerStruct2.title = strLJFF;
                tagInteractionStickerStruct2.type = 3;
                tagInteractionStickerStruct2.orientation = 0;
                function12.invoke(tagInteractionStickerStruct2);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create userItem: ");
            sb2.append(c1396660mL7);
            sb2.append(", uid: ");
            if (c1396660mL7 != null) {
                strLIZJ = c1396660mL7.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb2.append(strLIZJ);
            StringBuilderCache.release(sb2);
            Function1<TagInteractionStickerStruct, Unit> function13 = this.c;
            TagInteractionStickerStruct tagInteractionStickerStruct3 = new TagInteractionStickerStruct();
            if (c1396660mL7 != null) {
                strLIZJ2 = c1396660mL7.LIZJ();
                strLJ = c1396660mL7.LJ();
            } else {
                strLIZJ2 = null;
                strLJ = null;
            }
            tagInteractionStickerStruct3.userTag = new UserTagInteractionStickerStruct(strLIZJ2, strLJ);
            if (c1396660mL7 != null) {
                strLJFF = c1396660mL7.LJFF();
            }
            tagInteractionStickerStruct3.title = strLJFF;
            tagInteractionStickerStruct3.type = 2;
            if (c1396660mL7 != null) {
                iLIZLLL = c1396660mL7.LIZLLL();
            }
            tagInteractionStickerStruct3.orientation = iLIZLLL;
            function13.invoke(tagInteractionStickerStruct3);
        }
        this.a.LJJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TagStickerPanel(Context context, TagStickerController tagStickerController, C743150Syk config, Function1<? super TagInteractionStickerStruct, Unit> callback) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagStickerController, "tagStickerController");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = tagStickerController;
        this.b = config;
        this.c = callback;
        this.d = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(context, this, 68));
        this.i = new CompositeDisposable();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(557));
        this.l = "custom";
        if (this.f == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35d1, this);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel");
            this.f = (TagStickerPanel) viewInflate;
            getTagViewPagerHelper().LIZIZ(this, getConfigHelper());
            View viewLIZ = LIZ(R.id.n6n);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, this);
            C1473905j4.LIZIZ(viewLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.luk), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.s3l), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.zxn), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._6l_res_0x7f0a056c), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.cg0), this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.fj7), this);
            this.n = new C1G4E(this);
            ViewPager viewPager = (ViewPager) LIZ(R.id.s3l);
            C1G4E c1g4e = this.n;
            C1G4E c1g4e2 = null;
            if (c1g4e == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1g4e = null;
            }
            viewPager.setAdapter(c1g4e);
            ((TabLayout) LIZ(R.id.zzn)).setupWithViewPager((ViewPager) LIZ(R.id.s3l));
            int size = ((ArrayList) getConfigHelper().LIZ).size();
            for (int i = 0; i < size; i++) {
                TabLayout.Tab tabAt = ((TabLayout) LIZ(R.id.zzn)).getTabAt(i);
                if (tabAt != null) {
                    tabAt.setText(((C1919460zwL) ((ArrayList) getConfigHelper().LIZ).get(i)).LIZIZ);
                }
            }
            ViewPager viewPager2 = (ViewPager) LIZ(R.id.s3l);
            C1G4E c1g4e3 = this.n;
            if (c1g4e3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1g4e3 = null;
            }
            viewPager2.addOnPageChangeListener(c1g4e3);
            C1G4E c1g4e4 = this.n;
            if (c1g4e4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1g4e2 = c1g4e4;
            }
            c1g4e2.onPageSelected(0);
            ((TextView) LIZ(R.id.zxw)).addTextChangedListener(new TextWatcher() { // from class: X.05La
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String strSubstring;
                    Intrinsics.checkNotNull(editable);
                    int iCodePointCount = Character.codePointCount(editable, 0, editable.length());
                    int i2 = CustomTagLengthLimit.get();
                    if (iCodePointCount > i2) {
                        CreativeStyleToastFactory.LIZJ(this.a.getContext(), "字数超过限制");
                        int selectionEnd = Selection.getSelectionEnd(editable);
                        String string = editable.toString();
                        String strSubstring2 = "";
                        if (selectionEnd == 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = string.substring(0, selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (selectionEnd != string.length()) {
                            strSubstring2 = string.substring(selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        }
                        int iCodePointCount2 = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                        StringBuilder sb = new StringBuilder();
                        int i3 = i2 - iCodePointCount2;
                        for (int i4 = 0; i4 < i3; i4++) {
                            sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
                        }
                        sb.append(strSubstring2);
                        ((TextView) this.a.LIZ(R.id.zxw)).setText(sb.toString());
                        Selection.setSelection(((AppCompatEditText) this.a.LIZ(R.id.zxw)).getText(), Math.min(((TextView) this.a.LIZ(R.id.zxw)).length() - strSubstring2.length(), ((TextView) this.a.LIZ(R.id.zxw)).length()));
                    }
                    if (TextUtils.isEmpty(editable)) {
                        ((ImageView) this.a.LIZ(R.id.cg0)).setVisibility(8);
                    } else {
                        ((ImageView) this.a.LIZ(R.id.cg0)).setVisibility(0);
                    }
                }
            });
            C1375690lnI c1375690lnI = new C1375690lnI(LIZ(R.id.y3p), (ViewPager) LIZ(R.id.s3l), true);
            this.j = c1375690lnI;
            Intrinsics.checkNotNull(c1375690lnI);
            c1375690lnI.LIZ(false);
            CompositeDisposable compositeDisposable = this.i;
            C1375690lnI c1375690lnI2 = this.j;
            Intrinsics.checkNotNull(c1375690lnI2);
            Observable<IInfoStickerDragCloseView$Event> observableHide = c1375690lnI2.LIZIZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            compositeDisposable.add(observableHide.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 244), 51), C567970M9g.LIZ));
            TagStickerController tagStickerController2 = this.a;
            tagStickerController2.getClass();
            tagStickerController2.s.getLifecycle().addObserver(this);
            TagStickerPanel tagStickerPanel = this.f;
            Intrinsics.checkNotNull(tagStickerPanel);
            long j = 0;
            this.g = new C2311471FTa(tagStickerPanel, j, j, 14);
        }
    }
}
