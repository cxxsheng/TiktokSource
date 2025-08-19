package com.bytedance.android.xr.group;

import X.C1819700xLR;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipServiceEmptyImpl implements IVoipService {
    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJ() {
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJFF(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJI(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJII(long j, Function1<? super Boolean, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIILLIIL(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIIZILJ(long j) {
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIJ(long j, String enterFrom, String clickFrom, boolean z, boolean z2, String str, Function2<? super Boolean, ? super String, Unit> function2, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIJJ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIL(long j, List<Pair<Long, String>> imUidList, List<String> list, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final List LJJ(Long l, String str) {
        return null;
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJI() {
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIFFI(Long l, List<Pair<Long, String>> uidList, Object obj, String editText, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJII(Long l, List<Pair<Long, String>> uidList, Object obj, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIII(long j, Long l, Object obj, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIIJ(long j, C1819700xLR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIIJZLJL(int i, VoipType voipType, Long l, Object obj, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(voipType, "voipType");
    }
}
