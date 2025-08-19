package com.bytedance.android.xrsdk.api.sdk;

import X.C1302200jsl;
import X.C1822760xQN;
import X.InterfaceC1813140xAr;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.push.PushBody;
import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcSdkServiceEmptyImpl implements IXrtcSdkService {
    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJ() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJFF(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJI(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJII(long j, Function1<? super Boolean, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIJ(HashMap<String, String> dict, Function1<Object, Unit> onResult) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIJJI(Long l, String str, Boolean bool) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJIIL() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIILLIIL(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIZILJ(long j) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJ(long j, String enterFrom, String clickFrom, boolean z, boolean z2, String str, Function2<? super Boolean, ? super String, Unit> function2, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJI(long j, Function6<? super Long, ? super Integer, ? super String, ? super List<Long>, ? super List<String>, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJJ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJJLI(String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIL(long j, List<Pair<Long, String>> imUidList, List<String> list, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final List LJJ(Long l, String str) {
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJI() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIIJZLJL() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIJIIJI(PushBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJIL(C1822760xQN message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJLIJ(Long l, List uidList, AwemeCallExtraParam awemeCallExtraParam, String editText, Function1 function1) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIL(long j, Long l, AwemeCallExtraParam awemeCallExtraParam, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJ(Long l, List uidList, AwemeCallExtraParam awemeCallExtraParam, Function0 function0) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJI(String str, boolean z) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJIL() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJ(Long l, String str, int i, int i2, Object obj, Function0<Unit> function0) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJJJI() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJIZL(int i, String str) {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJJ(String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJJL(int i, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        Intrinsics.checkNotNullParameter(individual, "individual");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void inject(InterfaceC1813140xAr mainProxy) {
        Intrinsics.checkNotNullParameter(mainProxy, "mainProxy");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean isInit() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final Pair<List<String>, List<String>> LJJIFFI() {
        return new Pair<>(null, null);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final Integer LJJII(String str) {
        return 0;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final Map<String, String> LJJIII(String str) {
        return new HashMap();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJL(Function0 onFail, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        onSuccess.invoke(null);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIZ(InitScene initScene, C1302200jsl listener) {
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onFailed(-1);
    }
}
