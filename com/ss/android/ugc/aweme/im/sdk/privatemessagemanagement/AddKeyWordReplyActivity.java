package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement;

import X.C05IM;
import X.C05QD;
import X.C1078990e4k;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321604zb;
import X.C1831510xeU;
import X.C1848800y6N;
import X.C1996407l9;
import X.C368400EPr;
import X.C577120MdX;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS642S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.adapter.KeyWordListAdapter;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.PrivateChatManagementApi;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyStatusEnum;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class AddKeyWordReplyActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int u = 0;
    public KeyWordListAdapter q;
    public KeyWordReplyInfo r;
    public int s;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 677));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 668));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 667));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 669));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 678));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 670));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 673));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 672));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10791m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 674));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 671));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 675));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 676));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10792t = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 318));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "AddKeyWordReplyActivity";
    }

    public final DmtEditText X3() {
        return (DmtEditText) this.f.getValue();
    }

    public final C05IM Y3() {
        return (C05IM) this.f10792t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        setResult(this.s, getIntent());
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void a4() {
        int length;
        TextView textView = (TextView) this.g.getValue();
        Editable text = X3().getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C577120MdX.LIZLLL(R.style.__res_0x7f1208dc, context, spannableStringBuilder, String.valueOf(length));
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C577120MdX.LIZLLL(R.style.__res_0x7f1208dc, context2, spannableStringBuilder, "/500");
        textView.setText(spannableStringBuilder);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.pri16.AddKeyWordReplyActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_AddKeyWordReplyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.pri16.AddKeyWordReplyActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_AddKeyWordReplyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c4() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo r0 = r4.r
            r2 = 1
            if (r0 == 0) goto L4c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isReviewState()
            if (r0 == 0) goto L4c
        Le:
            r2 = 0
        Lf:
            kotlin.Lazy r0 = r4.e
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar r1 = (com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar) r1
            r0 = 2131836890(0x7f113fda, float:1.930696E38)
            r1.setRightText(r0)
            kotlin.Lazy r0 = r4.e
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar r1 = (com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar) r1
            r0 = 2131099990(0x7f060156, float:1.7812349E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r1.setRightTextColor(r0)
            kotlin.Lazy r0 = r4.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar r0 = (com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar) r0
            android.view.ViewGroup r1 = r0.getRightView()
            if (r1 == 0) goto L47
            r1.setEnabled(r2)
            if (r2 == 0) goto L48
            r0 = 1065353216(0x3f800000, float:1.0)
        L44:
            r1.setAlpha(r0)
        L47:
            return
        L48:
            r0 = 1051595899(0x3eae147b, float:0.34)
            goto L44
        L4c:
            com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r4.X3()
            android.text.Editable r0 = r0.getText()
            java.lang.String r3 = ""
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L68
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L69
        L68:
            r1 = r3
        L69:
            com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo r0 = r4.r
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getReplyText()
            if (r0 == 0) goto L7e
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L7e
            r3 = r0
        L7e:
            boolean r0 = android.text.TextUtils.equals(r1, r3)
            if (r0 == 0) goto L8c
            X.05IM r0 = r4.Y3()
            boolean r0 = r0.c
            if (r0 == 0) goto Le
        L8c:
            int r0 = r1.length()
            if (r0 <= 0) goto Le
            X.05IM r0 = r4.Y3()
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.String>> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Le
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity.c4():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBackPressed() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo r0 = r4.r
            r2 = 1
            if (r0 == 0) goto L12
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isReviewState()
            if (r0 == 0) goto L12
        Le:
            r4.finish()
            return
        L12:
            com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r4.X3()
            android.text.Editable r0 = r0.getText()
            java.lang.String r3 = ""
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L2e
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L2f
        L2e:
            r1 = r3
        L2f:
            com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo r0 = r4.r
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getReplyText()
            if (r0 == 0) goto L44
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L44
            r3 = r0
        L44:
            com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo r0 = r4.r
            if (r0 != 0) goto La8
            int r0 = r1.length()
            if (r0 > 0) goto L64
            X.05IM r0 = r4.Y3()
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.String>> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Le
        L64:
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r2 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            r2.<init>(r4)
            r0 = 2131839161(0x7f1148b9, float:1.9311566E38)
            r2.setMessage(r0)
            r0 = 1099431936(0x41880000, float:17.0)
            r2.setMessageTextSize(r0)
            r0 = 2131100047(0x7f06018f, float:1.7812464E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r2.setPositiveTextColor(r0)
            r0 = 2131100048(0x7f060190, float:1.7812466E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r4, r0)
            r2.setNegativeTextColor(r0)
            X.0xec r1 = new X.0xec
            r1.<init>()
            r0 = 2131837003(0x7f11404b, float:1.9307189E38)
            r2.setNegativeButton(r0, r1)
            Y.ACListenerS531S0100000_2 r1 = new Y.ACListenerS531S0100000_2
            r0 = 24
            r1.<init>(r4, r0)
            r0 = 2131839160(0x7f1148b8, float:1.9311564E38)
            r2.setPositiveButton(r0, r1)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r2.create()
            r0.showDmtDialog()
            return
        La8:
            boolean r0 = android.text.TextUtils.equals(r1, r3)
            if (r0 == 0) goto L64
            X.05IM r0 = r4.Y3()
            boolean r0 = r0.c
            if (r0 == 0) goto Le
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity.onBackPressed():void");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void Z3(boolean z) {
        String string;
        List listEmptyList;
        String string2;
        this.s = 1;
        Editable text = X3().getText();
        if (text == null || (string2 = text.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
            string = "";
        }
        int replyId = 0;
        if (z) {
            final C05IM c05imY3 = Y3();
            KeyWordReplyInfo keyWordReplyInfo = this.r;
            if (keyWordReplyInfo != null) {
                replyId = keyWordReplyInfo.getReplyId();
            }
            c05imY3.d.setValue(Boolean.TRUE);
            PrivateChatManagementApi.LIZ.getClass();
            C1831510xeU.LIZJ(PrivateChatManagementApi.Companion.LIZIZ.getValue().deleteKeyWordReplyInfo(new C368400EPr(replyId)), new ApiObserver<BaseResponse>() { // from class: X.0uTR
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(BaseResponse baseResponse) {
                    c05imY3.d.setValue(Boolean.FALSE);
                    c05imY3.e.setValue(baseResponse);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    c05imY3.d.setValue(Boolean.FALSE);
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
                }
            }, null);
            C1848800y6N.LJJIII("delete", "");
            return;
        }
        final C05IM c05imY32 = Y3();
        KeyWordReplyInfo keyWordReplyInfo2 = this.r;
        if (keyWordReplyInfo2 != null) {
            replyId = keyWordReplyInfo2.getReplyId();
        }
        c05imY32.getClass();
        List<String> value = c05imY32.a.getValue();
        if (value == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c05imY32.d.setValue(Boolean.TRUE);
        C1078990e4k c1078990e4k = new C1078990e4k(replyId, 1, string, listEmptyList);
        PrivateChatManagementApi.LIZ.getClass();
        C1831510xeU.LIZJ(PrivateChatManagementApi.Companion.LIZIZ.getValue().saveKeyWordReplyInfo(c1078990e4k), new ApiObserver<BaseResponse>() { // from class: X.0uTQ
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                c05imY32.d.setValue(Boolean.FALSE);
                c05imY32.e.setValue(baseResponse);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                String errorMsg;
                ApiServerException apiServerException;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                c05imY32.d.setValue(Boolean.FALSE);
                String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114529);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                boolean z2 = e instanceof ApiServerException;
                ApiServerException apiServerException2 = null;
                if (z2) {
                    apiServerException2 = (ApiServerException) e;
                }
                if (apiServerException2 != null && (errorMsg = apiServerException2.getErrorMsg()) != null && IMExtensionsKt.isNonNullOrEmpty(errorMsg) && (!z2 || (apiServerException = (ApiServerException) e) == null || (string3 = apiServerException.getErrorMsg()) == null)) {
                    string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114529);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), string3, 0, 12);
            }
        }, null);
        C1848800y6N.LJJIII("confirm", C1996407l9.LIZ(listEmptyList));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        KeyWordReplyInfo keyWordReplyInfo;
        String replyText;
        List<String> arrayList;
        int value;
        List<String> keyWordList;
        String name = AddKeyWordReplyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d162c);
        this.q = new KeyWordListAdapter();
        ((RecyclerView) this.h.getValue()).setLayoutManager(new FlexboxLayoutManager(this, 0));
        ((RecyclerView) this.h.getValue()).setAdapter(this.q);
        Y3().a.observe(this, new C1321604zb(new ALambdaS886S0100000_2(this, 266)));
        Y3().d.observe(this, new C1321604zb(new ALambdaS911S0100000_27(this, 49)));
        Y3().e.observe(this, new C1321604zb(new ALambdaS920S0100000_36(this, 335)));
        Y3().b.observe(this, new C1321604zb(new ALambdaS920S0100000_36(this, 336)));
        ((ImTextTitleBar) this.e.getValue()).setTitle(R.string.__res_0x7f113b05);
        c4();
        a4();
        ((ImTextTitleBar) this.e.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xea
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                this.Z3(false);
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                C1749930vWu.LIZJ(this.LIZ, this.X3());
                this.onBackPressed();
            }
        });
        X3().setFilters(new InputFilter[]{new C05QD() { // from class: X.05QE
            @Override // X.C05QD, android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                return super.filter(source, i, i2, spanned, i3, i4);
            }
        }});
        X3().addTextChangedListener(new TextWatcher() { // from class: X.0xeb
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.c4();
                this.a.a4();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(X3(), new ATListenerS642S0100000_36(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(X3(), new ACListenerS40S0100000_2(this, 2854));
        Serializable serializableExtra = getIntent().getSerializableExtra("key_word_reply_info");
        HashSet<String> hashSet = null;
        if (serializableExtra instanceof KeyWordReplyInfo) {
            keyWordReplyInfo = (KeyWordReplyInfo) serializableExtra;
        } else {
            keyWordReplyInfo = null;
        }
        this.r = keyWordReplyInfo;
        DmtEditText dmtEditTextX3 = X3();
        KeyWordReplyInfo keyWordReplyInfo2 = this.r;
        if (keyWordReplyInfo2 != null) {
            replyText = keyWordReplyInfo2.getReplyText();
        } else {
            replyText = null;
        }
        dmtEditTextX3.setText(replyText);
        MutableLiveData<List<String>> mutableLiveData = Y3().a;
        KeyWordReplyInfo keyWordReplyInfo3 = this.r;
        if (keyWordReplyInfo3 == null || (keyWordList = keyWordReplyInfo3.getKeyWordList()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) keyWordList)) == null) {
            arrayList = new ArrayList<>();
        }
        mutableLiveData.setValue(arrayList);
        MutableLiveData<Integer> mutableLiveData2 = Y3().b;
        KeyWordReplyInfo keyWordReplyInfo4 = this.r;
        if (keyWordReplyInfo4 != null) {
            value = keyWordReplyInfo4.getStatus();
        } else {
            value = KeyWordReplyStatusEnum.Pass.getValue();
        }
        mutableLiveData2.setValue(Integer.valueOf(value));
        C05IM c05imY3 = Y3();
        Serializable serializableExtra2 = getIntent().getSerializableExtra("other_key_word");
        if (serializableExtra2 instanceof HashSet) {
            hashSet = (HashSet) serializableExtra2;
        }
        c05imY3.f = hashSet;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AddKeyWordReplyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
