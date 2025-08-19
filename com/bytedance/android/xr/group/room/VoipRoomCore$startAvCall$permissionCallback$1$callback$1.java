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
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class VoipRoomCore$startAvCall$permissionCallback$1$callback$1 extends AbstractC1816710xGc<ResultData<VoipInfoV2>> {
    public final /* synthetic */ StartCallPointer LIZLLL;
    public final /* synthetic */ long LJ;
    public final /* synthetic */ XrMediaType LJFF;
    public final /* synthetic */ XrFromPage LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ XrBizType LJIIIIZZ;
    public final /* synthetic */ VoipRoomCore LJIIIZ;
    public final /* synthetic */ Object LJIIJ;
    public final /* synthetic */ boolean LJIIJJI;
    public final /* synthetic */ Long LJIIL;
    public final /* synthetic */ List<Pair<Long, String>> LJIILIIL;
    public final /* synthetic */ Integer LJIILJJIL;
    public final /* synthetic */ Function0<Unit> LJIILL;
    public final /* synthetic */ Integer[] LJIILLIIL;

    @Override // X.AbstractC1816710xGc
    public final C1816720xGd LIZ() {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        return new C1816720xGd("put", null, this.LJ, "caller", UGCMonitor.TYPE_VIDEO, "group", "caller", null, 130);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onSuccess(Object obj, List list) throws JSONException {
        final ResultData resultData = (ResultData) obj;
        final long jCalCulateRecordTime = this.LIZLLL.calCulateRecordTime();
        this.LIZLLL.setDurationNetwork(jCalCulateRecordTime - this.LJ);
        super.onSuccess(resultData, list);
        C1817750xII.LIZIZ("/im/voip/call/create/", this.LJFF, this.LJI.getValue(), VoipStartFailedReason.SUCCESS);
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        String str = this.LJII;
        final XrBizType xrBizType = this.LJIIIIZZ;
        final VoipRoomCore voipRoomCore = this.LJIIIZ;
        final Object obj2 = this.LJIIJ;
        final boolean z = this.LJIIJJI;
        final Long l = this.LJIIL;
        final XrMediaType xrMediaType = this.LJFF;
        final XrFromPage xrFromPage = this.LJI;
        final List<Pair<Long, String>> list2 = this.LJIILIIL;
        final long j = this.LJ;
        final Integer num = this.LJIILJJIL;
        final StartCallPointer startCallPointer = this.LIZLLL;
        final Function0<Unit> function0 = this.LJIILL;
        AvCallFrequencyChecker.LIZIZ(str, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1$callback$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:110:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x020e  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0212 A[PHI: r24
              0x0212: PHI (r24v6 java.lang.String) = (r24v0 java.lang.String), (r24v7 java.lang.String) binds: [B:118:0x0210, B:116:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:142:0x026a  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x0283 A[LOOP:1: B:144:0x027d->B:146:0x0283, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:147:0x029b  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x029e  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x02a1 A[PHI: r24
              0x02a1: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v6 java.lang.String), (r24v6 java.lang.String) binds: [B:118:0x0210, B:120:0x0214, B:122:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:151:0x02a5 A[PHI: r24 r26
              0x02a5: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v5 java.lang.String), (r24v5 java.lang.String), (r24v5 java.lang.String) binds: [B:149:0x02a1, B:125:0x0220, B:127:0x0226, B:129:0x022e] A[DONT_GENERATE, DONT_INLINE]
              0x02a5: PHI (r26v1 java.lang.String) = (r26v0 java.lang.String), (r26v4 java.lang.String), (r26v4 java.lang.String), (r26v4 java.lang.String) binds: [B:149:0x02a1, B:125:0x0220, B:127:0x0226, B:129:0x022e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:178:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:201:0x03af  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x03dc  */
            /* JADX WARN: Removed duplicated region for block: B:208:0x03e0  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01af  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r38) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 996
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1$callback$1$onSuccess$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, true);
    }

    @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
    public final void onError(final C1824690xTU errorData, final List<? extends XQNameValuePair> list) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
        AvCallFrequencyChecker.LIZIZ(this.LJII, AFLambdaS394S0000000_36.get$arr$(29), false);
        this.LJIIIZ.LIZJ(true);
        int i = errorData.LIZ;
        if (i == 10002) {
            final VoipRoomCore voipRoomCore = this.LJIIIZ;
            final Long l = this.LJIIL;
            final List<Pair<Long, String>> list2 = this.LJIILIIL;
            final Object obj = this.LJIIJ;
            final Function0<Unit> function0 = this.LJIILL;
            Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1$callback$1$onError$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                    if (bool.booleanValue()) {
                        voipRoomCore.LJIJ(l, list2, obj, function0, new Integer[0]);
                    } else {
                        super/*X.0xGc*/.onError(errorData, list);
                    }
                    return Unit.INSTANCE;
                }
            };
            voipRoomCore.getClass();
            VoipRoomCore.LJIIJ(errorData, function1);
        } else if (i == 9986) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb05, ToastType.TYPE_SHOW_GLOBAL, null, 9);
        } else if (((List) SafeNotifyHelper.LIZ.getValue()).contains(Integer.valueOf(i))) {
            int i2 = errorData.LIZ;
            String value = this.LJI.getValue();
            String value2 = this.LJFF.getValue();
            List<Pair<Long, String>> list3 = this.LJIILIIL;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                Object first = ((Pair) it.next()).getFirst();
                if (first != null) {
                    arrayList.add(first);
                }
            }
            final VoipRoomCore voipRoomCore2 = this.LJIIIZ;
            final Long l2 = this.LJIIL;
            final List<Pair<Long, String>> list4 = this.LJIILIIL;
            final Object obj2 = this.LJIIJ;
            final Function0<Unit> function02 = this.LJIILL;
            final Integer[] numArr = this.LJIILLIIL;
            SafeNotifyHelper.LJFF(i2, value, value2, arrayList, new Function0<Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$startAvCall$permissionCallback$1$callback$1$onError$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    voipRoomCore2.LJIJ(l2, list4, obj2, function02, (Integer[]) ArraysKt___ArraysJvmKt.plus((Object[]) numArr, (Object[]) new Integer[]{Integer.valueOf(errorData.LIZ)}));
                    return Unit.INSTANCE;
                }
            }, new ALambdaS310S0300000_36(this, (VoipRoomCore$startAvCall$permissionCallback$1$callback$1) errorData, (C1824690xTU) list, (List<? extends XQNameValuePair>) 14));
        } else {
            super.onError(errorData, list);
        }
        C1817750xII.LIZ("/im/voip/call/create/", this.LJFF, this.LJI.getValue(), errorData.LIZ, errorData.LIZJ);
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        VoipRoomCore voipRoomCore3 = this.LJIIIZ;
        List<Pair<Long, String>> list5 = this.LJIILIIL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it2 = list5.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((Number) ((Pair) it2.next()).getFirst()).longValue()));
        }
        voipRoomCore3.getClass();
        String strLJII = VoipRoomCore.LJII(arrayList2);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJ);
        XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
        String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(CallType.Call_TYPE_MULT.getValue()));
        Integer num = this.LJIILJJIL;
        if (num != null && num.intValue() == 1) {
            str = "new_audio";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        XrRtcMonitorHelper.LJJIJIIJIL(this.LJIIIIZZ, null, strLJII, Integer.valueOf(iCurrentTimeMillis), "0", String.valueOf(errorData.LIZ), strLJI, str, "caller", null, 2, 59402);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoipRoomCore$startAvCall$permissionCallback$1$callback$1(StartCallPointer startCallPointer, long j, XrMediaType xrMediaType, XrFromPage xrFromPage, String str, XrBizType xrBizType, VoipRoomCore voipRoomCore, Object obj, boolean z, Long l, List<Pair<Long, String>> list, Integer num, Function0<Unit> function0, Integer[] numArr) {
        super(true, false, 6);
        this.LIZLLL = startCallPointer;
        this.LJ = j;
        this.LJFF = xrMediaType;
        this.LJI = xrFromPage;
        this.LJII = str;
        this.LJIIIIZZ = xrBizType;
        this.LJIIIZ = voipRoomCore;
        this.LJIIJ = obj;
        this.LJIIJJI = z;
        this.LJIIL = l;
        this.LJIILIIL = list;
        this.LJIILJJIL = num;
        this.LJIILL = function0;
        this.LJIILLIIL = numArr;
    }
}
