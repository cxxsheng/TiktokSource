package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.C0XNL;
import X.C13383055m;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.SearchHeadListView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SearchHeadListView extends LinearLayout {
    public int a;
    public Function1<? super String, Unit> b;
    public Function0<Unit> c;
    public Function1<? super User, Unit> d;
    public Function0<Unit> e;
    public final List<User> f;
    public final View g;
    public final RecyclerView h;
    public final ImageView i;
    public final EditText j;
    public final ImageView k;
    public final C13383055m l;

    public final Function1<User, Unit> getOnAvatarClickListener() {
        return this.d;
    }

    public final Function0<Unit> getOnDelKeyClickListener() {
        return this.e;
    }

    public final Function0<Unit> getOnSearchEditTextTouchListener() {
        return this.c;
    }

    public final Function1<String, Unit> getOnSearchKeywordChangeListener() {
        return this.b;
    }

    public final int getSoftInputMode() {
        return this.a;
    }

    public final void LIZ() {
        InputMethodManager inputMethodManager;
        this.j.clearFocus();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (activity != null && activity.getCurrentFocus() != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
        }
    }

    public final void setOnAvatarClickListener(Function1<? super User, Unit> function1) {
        this.d = function1;
    }

    public final void setOnDelKeyClickListener(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setOnSearchEditTextTouchListener(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setOnSearchKeywordChangeListener(Function1<? super String, Unit> function1) {
        this.b = function1;
    }

    public final void setSoftInputMode(int i) {
        this.a = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exc7.ui.SearchHeadListView", "com_ss_android_ugc_aweme_shortvideo_exclude_ui_SearchHeadListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchHeadListView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 48;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d20da, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.g = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.j = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.k = imageView;
        C13383055m c13383055m = new C13383055m((LifecycleOwner) context, arrayList, new ALambdaS893S0100000_9(this, 536));
        this.l = c13383055m;
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 95.0f));
        FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context);
        fixedSizeLinearLayoutManager.a = screenWidth;
        recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
        recyclerView.setAdapter(c13383055m);
        recyclerView.setHorizontalScrollBarEnabled(true);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0Gea
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66) {
                    if (i == 67 && keyEvent.getAction() == 0) {
                        Editable text = this.a.j.getText();
                        if (text == null || text.length() == 0) {
                            Function0<Unit> onDelKeyClickListener = this.a.getOnDelKeyClickListener();
                            if (onDelKeyClickListener != null) {
                                onDelKeyClickListener.invoke();
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                this.a.LIZ();
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new View.OnTouchListener() { // from class: X.0Ged
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Activity activity;
                Window window;
                Context context2 = context;
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                if (activity != null && (window = activity.getWindow()) != null && motionEvent != null && motionEvent.getAction() == 0) {
                    SearchHeadListView searchHeadListView = this;
                    Function0<Unit> onSearchEditTextTouchListener = searchHeadListView.getOnSearchEditTextTouchListener();
                    if (onSearchEditTextTouchListener != null) {
                        onSearchEditTextTouchListener.invoke();
                    }
                    window.setSoftInputMode(searchHeadListView.getSoftInputMode());
                }
                return false;
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0Geb
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable != null) {
                    string = editable.toString();
                } else {
                    string = null;
                }
                Function1<String, Unit> onSearchKeywordChangeListener = this.a.getOnSearchKeywordChangeListener();
                if (onSearchKeywordChangeListener != null) {
                    onSearchKeywordChangeListener.invoke(string);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s) && this.a.k.getVisibility() == 8) {
                    this.a.k.setVisibility(0);
                } else {
                    if (!TextUtils.isEmpty(s) || this.a.k.getVisibility() != 0) {
                        return;
                    }
                    this.a.k.setVisibility(8);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3928));
    }
}
