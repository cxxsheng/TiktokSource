package com.ss.android.ugc.aweme.minigame_impl.merge.permission.view;

import X.C2236801CZv;
import X.C709802j7;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthItem;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthProtocol;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.MglServerPermissionApi;
import com.ss.android.ugc.aweme.minigame_impl.merge.permission.SaveServerPermissionsInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ServerPermissionAuthDialog extends AppCompatDialogFragment {
    public String authChannel;
    public String authScene;
    public String authSource;
    public OnMiniGameAuthorizeEventListener eventListener;
    public Boolean isFullScreen;
    public String mpId;
    public MglServerPermissionAuthPopupConfig popupModel;
    public Map<String, ? extends Object> trackParams;

    public ServerPermissionAuthDialog() {
        this.isFullScreen = Boolean.FALSE;
    }

    private final boolean isActivityLandscape() {
        if (getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        setDialogWindowAttributes(window);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    public final void updateRefuseStatusIfNeed() {
        ?? EmptyList;
        List<MglServerPermissionAuthItem> authItems;
        String authEntity = null;
        if (!Intrinsics.areEqual(this.authSource, "setting")) {
            MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig = this.popupModel;
            if (mglServerPermissionAuthPopupConfig != null && (authItems = mglServerPermissionAuthPopupConfig.getAuthItems()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : authItems) {
                    if (!TextUtils.isEmpty(((MglServerPermissionAuthItem) obj).getScope())) {
                        arrayList.add(obj);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    EmptyList.add(new MglServerPermissionAuthModel(((MglServerPermissionAuthItem) it.next()).getScope(), 2));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            MglServerPermissionApi.LIZ.getClass();
            MglServerPermissionApi mglServerPermissionApiLIZ = C2236801CZv.LIZ();
            String str = this.mpId;
            String str2 = this.authSource;
            MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig2 = this.popupModel;
            if (mglServerPermissionAuthPopupConfig2 != null) {
                authEntity = mglServerPermissionAuthPopupConfig2.getAuthEntity();
            }
            IMExtKt.composeNetwork(mglServerPermissionApiLIZ.saveMglServerPermissions(new SaveServerPermissionsInfo(str, EmptyList, str2, authEntity))).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 275), 55), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 276), 55));
            return;
        }
        OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener = this.eventListener;
        if (onMiniGameAuthorizeEventListener != null) {
            OnMiniGameAuthorizeEventListener.DefaultImpls.onAuthorizeRejectResult$default(onMiniGameAuthorizeEventListener, -1, null, 2, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12089a);
    }

    private final String getAuthChannel(String str) {
        if (Intrinsics.areEqual(str, "setting")) {
            return "mirco_game_set";
        }
        if (Intrinsics.areEqual(str, "api")) {
            return "mirco_game_cp";
        }
        if (str != null) {
            return str;
        }
        return "other";
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public final void openWebViewSchema(String str) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//webview/");
        if (!(getContext() instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", str);
        smartRouteBuildRoute.open();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog appCompatDialog;
        Context context = getContext();
        if (Intrinsics.areEqual(this.isFullScreen, Boolean.FALSE) && context != null) {
            appCompatDialog = new BottomSheetDialog(context, getTheme());
        } else {
            appCompatDialog = new AppCompatDialog(context, getTheme());
        }
        setTransparentStatusBar(appCompatDialog.getWindow());
        return appCompatDialog;
    }

    private final void setDialogWindowAttributes(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int iDip2Px = -1;
        if (isActivityLandscape()) {
            boolean zIsPad = ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isPad();
            if (window != null) {
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 375.0f);
                if (zIsPad) {
                    iDip2Px = (int) UIUtils.dip2Px(getContext(), 390.0f);
                }
                window.setLayout(iDip2Px2, iDip2Px);
                window.setGravity(8388693);
                window.setWindowAnimations(R.style.__res_0x7f120960);
            }
        } else if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
        if (Intrinsics.areEqual(this.isFullScreen, Boolean.TRUE) && window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5894);
        }
    }

    private final SpannableString createPrivacyProtocolSpan(MglServerPermissionAuthProtocol mglServerPermissionAuthProtocol) {
        int iIndexOf$default;
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mglServerPermissionAuthProtocol.getTitle());
        Map<String, String> protocols = mglServerPermissionAuthProtocol.getProtocols();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : protocols.entrySet()) {
            if (!TextUtils.isEmpty(entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (final Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(TuplesKt.to(entry2.getKey(), new ClickableSpan() { // from class: X.1CcB
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (C709802j7.LIZIZ()) {
                        this.a.openWebViewSchema(entry2.getValue());
                        return;
                    }
                    OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener = this.a.eventListener;
                    if (onMiniGameAuthorizeEventListener == null) {
                        return;
                    }
                    onMiniGameAuthorizeEventListener.onDialogProtocolClick(entry2.getValue());
                }
            }));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String title = mglServerPermissionAuthProtocol.getTitle();
            if (title != null && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) title, (String) pair.getFirst(), 0, false, 6, (Object) null)) >= 0) {
                spannableStringBuilder.setSpan(pair.getSecond(), iIndexOf$default, ((String) pair.getFirst()).length() + iIndexOf$default, 17);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void showToast(Context context, String str) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, str, null, null, 0, false, null, false, 236, null);
    }

    public final void commitAuthorizeEvent(String str, Map<String, ? extends Object> map) {
        String authEntity;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("_param_for_special", "micro_game");
        eventJsonBuilderNewBuilder.addValuePair("mp_id", this.mpId);
        MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig = this.popupModel;
        if (mglServerPermissionAuthPopupConfig != null) {
            authEntity = mglServerPermissionAuthPopupConfig.getAuthEntity();
        } else {
            authEntity = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("authorization_entity", authEntity);
        eventJsonBuilderNewBuilder.addValuePair("authorization_scene", this.authScene);
        eventJsonBuilderNewBuilder.addValuePair("authorization_channel", this.authChannel);
        Map<String, ? extends Object> map2 = this.trackParams;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                eventJsonBuilderNewBuilder.addValuePair(entry.getKey(), entry.getValue().toString());
            }
        }
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry2 : map.entrySet()) {
                eventJsonBuilderNewBuilder.addValuePair(entry2.getKey(), entry2.getValue().toString());
            }
        }
        if (C709802j7.LIZIZ()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog", "com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog", "commitAuthorizeEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            return;
        }
        OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener = this.eventListener;
        if (onMiniGameAuthorizeEventListener == null) {
            return;
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        onMiniGameAuthorizeEventListener.onDialogMobEvent(str, jSONObjectBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0139  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d253b, viewGroup, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ServerPermissionAuthDialog(com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig r13, java.lang.String r14, java.lang.String r15, java.util.Map<java.lang.String, ? extends java.lang.Object> r16, java.lang.Boolean r17, com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener r18) {
        /*
            r12 = this;
            java.lang.String r0 = "popupModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r12.<init>()
            r12.popupModel = r13
            r12.mpId = r14
            r12.authSource = r15
            r0 = r16
            r12.trackParams = r0
            r0 = r17
            r12.isFullScreen = r0
            r0 = r18
            r12.eventListener = r0
            java.lang.String r0 = r12.getAuthChannel(r15)
            r12.authChannel = r0
            java.util.List r0 = r13.getAuthItems()
            if (r0 == 0) goto L81
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L2f:
            boolean r0 = r3.hasNext()
            r2 = 1
            if (r0 == 0) goto L4c
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthItem r0 = (com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthItem) r0
            java.lang.String r0 = r0.getScope()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = r2 ^ r0
            if (r2 == 0) goto L2f
            r4.add(r1)
            goto L2f
        L4c:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r4.iterator()
        L5b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r1.next()
            com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthItem r0 = (com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthItem) r0
            java.lang.String r4 = r0.getScope()
            char[] r5 = new char[r2]
            r6 = 0
            r0 = 46
            r5[r6] = r0
            r8 = 6
            r9 = 0
            r7 = r6
            java.util.List r0 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            r3.add(r0)
            goto L5b
        L81:
            java.lang.String r0 = ""
            goto L94
        L84:
            java.lang.String r4 = ","
            r5 = 0
            r7 = 0
            r10 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r11 = r5
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 == 0) goto L81
        L94:
            r12.authScene = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.permission.view.ServerPermissionAuthDialog.<init>(com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig, java.lang.String, java.lang.String, java.util.Map, java.lang.Boolean, com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener):void");
    }
}
