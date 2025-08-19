package com.bytedance.android.xr.group.room;

import X.AbstractC1816710xGc;
import X.C1816720xGd;
import X.C1817750xII;
import X.C1820260xML;
import X.C1824690xTU;
import com.bd.im.model.xr.StartCallPointer;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.group.VoipStartFailedReason;
import com.bytedance.android.xr.utils.SafeNotifyHelper;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1 extends AbstractC1816710xGc<ResultData<VoipInfoV2>> {
    public final /* synthetic */ StartCallPointer LIZLLL;
    public final /* synthetic */ long LJ;
    public final /* synthetic */ XrMediaType LJFF;
    public final /* synthetic */ XrFromPage LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ Ref.ObjectRef<XrBizType> LJIIIIZZ;
    public final /* synthetic */ VoipRoomCore LJIIIZ;
    public final /* synthetic */ Object LJIIJ;
    public final /* synthetic */ boolean LJIIJJI;
    public final /* synthetic */ Long LJIIL;
    public final /* synthetic */ String LJIILIIL;
    public final /* synthetic */ VoipType LJIILJJIL;
    public final /* synthetic */ int LJIILL;
    public final /* synthetic */ Function0<Unit> LJIILLIIL;
    public final /* synthetic */ Integer[] LJIIZILJ;

    @Override // X.AbstractC1816710xGc
    public final C1816720xGd LIZ() {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        return new C1816720xGd("put", null, this.LJ, "caller", UGCMonitor.TYPE_VIDEO, "personal", "caller", null, 130);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onSuccess(Object obj, List list) throws JSONException {
        final ResultData resultData = (ResultData) obj;
        final long jCalCulateRecordTime = this.LIZLLL.calCulateRecordTime();
        this.LIZLLL.setDurationNetwork(jCalCulateRecordTime - this.LJ);
        super.onSuccess(resultData, list);
        C1817750xII.LIZIZ("/im/voip/put/v2/", this.LJFF, this.LJI.getValue(), VoipStartFailedReason.SUCCESS);
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        String str = this.LJII;
        final Ref.ObjectRef<XrBizType> objectRef = this.LJIIIIZZ;
        final VoipRoomCore voipRoomCore = this.LJIIIZ;
        final Object obj2 = this.LJIIJ;
        final boolean z = this.LJIIJJI;
        final Long l = this.LJIIL;
        final XrFromPage xrFromPage = this.LJI;
        final String str2 = this.LJIILIIL;
        final long j = this.LJ;
        final VoipType voipType = this.LJIILJJIL;
        final int i = this.LJIILL;
        final StartCallPointer startCallPointer = this.LIZLLL;
        final Function0<Unit> function0 = this.LJIILLIIL;
        AvCallFrequencyChecker.LIZIZ(str, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:109:0x01ea  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x01f5  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x020f  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0215  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0219  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0231  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0235 A[PHI: r24
              0x0235: PHI (r24v5 java.lang.String) = (r24v0 java.lang.String), (r24v6 java.lang.String) binds: [B:132:0x0233, B:130:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:137:0x023f A[PHI: r24
              0x023f: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v5 java.lang.String), (r24v5 java.lang.String) binds: [B:132:0x0233, B:134:0x0237, B:136:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:139:0x0243 A[PHI: r24 r26
              0x0243: PHI (r24v4 java.lang.String) = (r24v1 java.lang.String), (r24v5 java.lang.String) binds: [B:138:0x0241, B:136:0x023d] A[DONT_GENERATE, DONT_INLINE]
              0x0243: PHI (r26v3 java.lang.String) = (r26v0 java.lang.String), (r26v4 java.lang.String) binds: [B:138:0x0241, B:136:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:198:0x038b A[PHI: r24 r26
              0x038b: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v4 java.lang.String), (r24v4 java.lang.String), (r24v4 java.lang.String) binds: [B:138:0x0241, B:140:0x0245, B:142:0x024b, B:144:0x0253] A[DONT_GENERATE, DONT_INLINE]
              0x038b: PHI (r26v1 java.lang.String) = (r26v0 java.lang.String), (r26v3 java.lang.String), (r26v3 java.lang.String), (r26v3 java.lang.String) binds: [B:138:0x0241, B:140:0x0245, B:142:0x024b, B:144:0x0253] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:199:0x038f  */
            /* JADX WARN: Removed duplicated region for block: B:204:0x03a0  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r50) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 942
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onSuccess$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, true);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onError(final C1824690xTU errorData, final List<? extends XQNameValuePair> list) throws JSONException {
        String strLJII;
        String str;
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        AvCallFrequencyChecker.LIZIZ(this.LJII, (VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onError$1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onError$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                bool.booleanValue();
                return Unit.INSTANCE;
            }
        }, false);
        this.LJIIIZ.LIZJ(true);
        int i = errorData.LIZ;
        if (i == 10002) {
            final VoipRoomCore voipRoomCore = this.LJIIIZ;
            final String str2 = this.LJIILIIL;
            final Long l = this.LJIIL;
            final int i2 = this.LJIILL;
            final VoipType voipType = this.LJIILJJIL;
            final Object obj = this.LJIIJ;
            final Function0<Unit> function0 = this.LJIILLIIL;
            Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onError$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                    if (bool.booleanValue()) {
                        voipRoomCore.LJIJI(str2, l, i2, voipType, obj, function0, new Integer[0]);
                    } else {
                        super/*X.0xGc*/.onError(errorData, list);
                    }
                    return Unit.INSTANCE;
                }
            };
            voipRoomCore.getClass();
            VoipRoomCore.LJIIJ(errorData, function1);
        } else if (i == 9986) {
            XrToast xrToast = XrToast.a;
            String str3 = errorData.LIZJ;
            ToastType toastType = ToastType.TYPE_SHOW_GLOBAL;
            xrToast.getClass();
            XrToast.LIZJ(null, str3, toastType, null);
        } else if (((List) SafeNotifyHelper.LIZ.getValue()).contains(Integer.valueOf(i))) {
            int i3 = errorData.LIZ;
            String value = this.LJFF.getValue();
            List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(this.LJIIL);
            final VoipRoomCore voipRoomCore2 = this.LJIIIZ;
            final String str4 = this.LJIILIIL;
            final Long l2 = this.LJIIL;
            final int i4 = this.LJIILL;
            final VoipType voipType2 = this.LJIILJJIL;
            final Object obj2 = this.LJIIJ;
            final Function0<Unit> function02 = this.LJIILLIIL;
            final Integer[] numArr = this.LJIIZILJ;
            SafeNotifyHelper.LJFF(i3, "personal", value, listListOfNotNull, new Function0<Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1$onError$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    voipRoomCore2.LJIJI(str4, l2, i4, voipType2, obj2, function02, (Integer[]) ArraysKt___ArraysJvmKt.plus((Object[]) numArr, (Object[]) new Integer[]{Integer.valueOf(errorData.LIZ)}));
                    return Unit.INSTANCE;
                }
            }, new ALambdaS310S0300000_36(this, (VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1) errorData, (C1824690xTU) list, (List<? extends XQNameValuePair>) 15));
        } else {
            super.onError(errorData, list);
        }
        C1817750xII.LIZ("/im/voip/put/v2/", this.LJFF, this.LJI.getValue(), errorData.LIZ, errorData.LIZJ);
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrBizType xrBizType = this.LJIIIIZZ.element;
        Long l3 = this.LJIIL;
        if (l3 == null) {
            strLJII = "";
        } else {
            VoipRoomCore voipRoomCore3 = this.LJIIIZ;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(l3);
            voipRoomCore3.getClass();
            strLJII = VoipRoomCore.LJII(arrayListArrayListOf);
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJ);
        String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(CallType.Call_TYPE_1V1.getValue()));
        if (this.LJIILJJIL == VoipType.VOIP_TYPE_AUDIO) {
            str = "audio";
        } else if (this.LJIILL == 1) {
            str = "new_audio";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        XrRtcMonitorHelper.LJJIJIIJIL(xrBizType, null, strLJII, Integer.valueOf(iCurrentTimeMillis), "0", String.valueOf(errorData.LIZ), strLJI, str, "caller", null, 1, 59402);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoipRoomCore$startAvCall1v1$permissionCallback$1$callback$1(StartCallPointer startCallPointer, long j, XrMediaType xrMediaType, XrFromPage xrFromPage, String str, Ref.ObjectRef<XrBizType> objectRef, VoipRoomCore voipRoomCore, Object obj, boolean z, Long l, String str2, VoipType voipType, int i, Function0<Unit> function0, Integer[] numArr) {
        super(true, false, 6);
        this.LIZLLL = startCallPointer;
        this.LJ = j;
        this.LJFF = xrMediaType;
        this.LJI = xrFromPage;
        this.LJII = str;
        this.LJIIIIZZ = objectRef;
        this.LJIIIZ = voipRoomCore;
        this.LJIIJ = obj;
        this.LJIIJJI = z;
        this.LJIIL = l;
        this.LJIILIIL = str2;
        this.LJIILJJIL = voipType;
        this.LJIILL = i;
        this.LJIILLIIL = function0;
        this.LJIIZILJ = numArr;
    }
}
