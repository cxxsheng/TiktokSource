package com.ss.android.ugc.aweme.im.sdk.relations;

import X.AbstractC397190Fb0;
import X.C0XNL;
import X.C1220130hkO;
import X.C1435805cv;
import X.C1843770xyG;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS148S0100000_8;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SearchHeadListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SearchHeadListView extends LinearLayout {
    public final View a;
    public final RecyclerView b;
    public final ImageView c;
    public final EditText d;
    public final ImageView e;
    public final SearchHeadListAdapter f;
    public AbstractC397190Fb0<?> g;
    public int h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchHeadListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getSoftInputMode() {
        return this.h;
    }

    public final void LIZ() {
        this.d.setText("");
    }

    public final void LIZJ() {
        this.d.clearFocus();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1220130hkO.LIZJ((Activity) context, this.d);
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.g;
        if (abstractC397190Fb0 != null) {
            abstractC397190Fb0.o.setValue(Boolean.FALSE);
        }
    }

    public final void setSoftInputMode(int i) {
        this.h = i;
    }

    public final void setListViewModel(AbstractC397190Fb0<?> abstractC397190Fb0) {
        MutableLiveData<Boolean> mutableLiveData;
        this.g = abstractC397190Fb0;
        if (abstractC397190Fb0 != null && (mutableLiveData = abstractC397190Fb0.r) != null) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, new AObjectS148S0100000_8(this, 11));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.SearchHeadListView", "com_ss_android_ugc_aweme_im_sdk_relations_SearchHeadListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<? extends IMContact> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.c.setVisibility(0);
            this.b.setVisibility(8);
            LIZJ();
        } else {
            this.c.setVisibility(8);
            this.b.setVisibility(0);
            AbstractC397190Fb0<?> abstractC397190Fb0 = this.g;
            if (abstractC397190Fb0 != null && abstractC397190Fb0.sl1() && list.size() > this.f.getItemCount()) {
                LIZ();
            }
        }
        SearchHeadListAdapter searchHeadListAdapter = this.f;
        ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 289);
        searchHeadListAdapter.getClass();
        C1843770xyG.LIZ(searchHeadListAdapter, list, aLambdaS839S0100000_8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchHeadListView(final Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b39, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = imageView;
        SearchHeadListAdapter searchHeadListAdapter = new SearchHeadListAdapter((LifecycleOwner) context, new ALambdaS892S0100000_8(this, 279));
        this.f = searchHeadListAdapter;
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 95.0f));
        this.h = 48;
        FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context);
        fixedSizeLinearLayoutManager.a = screenWidth;
        recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
        recyclerView.setAdapter(searchHeadListAdapter);
        recyclerView.setHorizontalScrollBarEnabled(true);
        recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0Fb1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                String strNl1;
                if (i2 != 66) {
                    if (i2 == 67 && keyEvent.getAction() == 1) {
                        AbstractC397190Fb0<?> abstractC397190Fb0 = this.a.g;
                        if (abstractC397190Fb0 == null || (strNl1 = abstractC397190Fb0.nl1()) == null || strNl1.length() == 0) {
                            AbstractC397190Fb0<?> abstractC397190Fb02 = this.a.g;
                            if (abstractC397190Fb02 != null) {
                                abstractC397190Fb02.ll1();
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                this.a.LIZJ();
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new View.OnTouchListener() { // from class: X.0Fb4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Activity activity;
                Window window;
                AbstractC397190Fb0<?> abstractC397190Fb0 = this.a.g;
                if (abstractC397190Fb0 != null) {
                    abstractC397190Fb0.o.setValue(Boolean.TRUE);
                }
                Context context2 = context;
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                if (activity != null && (window = activity.getWindow()) != null && motionEvent != null && motionEvent.getAction() == 0) {
                    SearchHeadListView searchHeadListView = this.a;
                    window.setSoftInputMode(searchHeadListView.getSoftInputMode());
                    AbstractC397190Fb0<?> abstractC397190Fb02 = searchHeadListView.g;
                    if (abstractC397190Fb02 != null) {
                        abstractC397190Fb02.tl1();
                    }
                }
                return false;
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0Fb3
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i2, int i3, int i4) {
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
                if (string != null && string.length() != 0) {
                    AbstractC397190Fb0<?> abstractC397190Fb0 = this.a.g;
                    if (abstractC397190Fb0 != null) {
                        abstractC397190Fb0.ul1(1);
                    }
                    AbstractC397190Fb0<?> abstractC397190Fb02 = this.a.g;
                    if (abstractC397190Fb02 != null) {
                        abstractC397190Fb02.search(string);
                        return;
                    }
                    return;
                }
                AbstractC397190Fb0<?> abstractC397190Fb03 = this.a.g;
                if (abstractC397190Fb03 != null) {
                    abstractC397190Fb03.ul1(0);
                }
                AbstractC397190Fb0<?> abstractC397190Fb04 = this.a.g;
                if (abstractC397190Fb04 == null) {
                    return;
                }
                abstractC397190Fb04.refresh();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s) && this.a.e.getVisibility() == 8) {
                    this.a.e.setVisibility(0);
                } else {
                    if (!TextUtils.isEmpty(s) || this.a.e.getVisibility() != 0) {
                        return;
                    }
                    this.a.e.setVisibility(8);
                }
            }
        });
        C1435805cv.LIZJ(imageView, "删除");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2863));
    }
}
