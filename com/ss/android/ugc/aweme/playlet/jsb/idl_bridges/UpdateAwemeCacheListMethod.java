package com.ss.android.ugc.aweme.playlet.jsb.idl_bridges;

import X.C13S7;
import X.InterfaceC807990Vg2;
import X.InterfaceC808000Vg3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.a1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes13.dex */
public final class UpdateAwemeCacheListMethod extends a1 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataType[] $VALUES;
        public static final DataType AWEME_ID;
        public static final DataType AWEME_STRUCT;
        public final Number value;

        public static EnumEntries<DataType> getEntries() {
            return $ENTRIES;
        }

        public final Number getValue() {
            return this.value;
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }

        static {
            DataType dataType = new DataType("AWEME_ID", 0, 0);
            AWEME_ID = dataType;
            DataType dataType2 = new DataType("AWEME_STRUCT", 1, 1);
            AWEME_STRUCT = dataType2;
            DataType[] dataTypeArr = {dataType, dataType2};
            $VALUES = dataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public DataType(String str, int i, Number number) {
            this.value = number;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OperationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OperationType[] $VALUES;
        public static final OperationType DELETE;
        public static final OperationType INSERT;
        public final Number value;

        public static EnumEntries<OperationType> getEntries() {
            return $ENTRIES;
        }

        public final Number getValue() {
            return this.value;
        }

        public static OperationType[] values() {
            return (OperationType[]) $VALUES.clone();
        }

        static {
            OperationType operationType = new OperationType("INSERT", 0, 0);
            INSERT = operationType;
            OperationType operationType2 = new OperationType("DELETE", 1, 1);
            DELETE = operationType2;
            OperationType[] operationTypeArr = {operationType, operationType2};
            $VALUES = operationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
        }

        public static OperationType valueOf(String str) {
            return (OperationType) Enum.valueOf(OperationType.class, str);
        }

        public OperationType(String str, int i, Number number) {
            this.value = number;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Object obj;
        ArrayList arrayList;
        String jSONString;
        Map map;
        String strJoinToString$default;
        InterfaceC808000Vg3 params = (InterfaceC808000Vg3) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle, params: ");
        sb.append(params.toJSON());
        ALog.i("UpdateAwemeCacheListMethod", StringBuilderCache.release(sb));
        Number dataType = params.getDataType();
        if (Intrinsics.areEqual(dataType, DataType.AWEME_ID.getValue())) {
            Number operationType = params.getOperationType();
            if (Intrinsics.areEqual(operationType, OperationType.INSERT.getValue())) {
                List<String> awemeIdList = params.getAwemeIdList();
                if (awemeIdList == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(awemeIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                    strJoinToString$default = "";
                }
                if (strJoinToString$default.length() == 0) {
                    ALog.e("UpdateAwemeCacheListMethod", "fetchAweme, aweme_id_list为空");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aweme_id_list is empty", null, 4, null);
                    return;
                } else {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UpdateAwemeCacheListMethod$fetchAwemeList$1(strJoinToString$default, callback, null), 3, null);
                    return;
                }
            }
            if (Intrinsics.areEqual(operationType, OperationType.DELETE.getValue())) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC807990Vg2.class));
                ((InterfaceC807990Vg2) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle, 未定义操作: operation_type: ");
            sb2.append(params.getOperationType());
            ALog.e("UpdateAwemeCacheListMethod", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("operation_type: ");
            sb3.append(params.getOperationType());
            sb3.append(" undefine");
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb3), null, 4, null);
            return;
        }
        if (!Intrinsics.areEqual(dataType, DataType.AWEME_STRUCT.getValue())) {
            return;
        }
        Number operationType2 = params.getOperationType();
        if (Intrinsics.areEqual(operationType2, OperationType.INSERT.getValue())) {
            Object params2 = bridgeContext.getBridgeCall().getParams();
            if ((params2 instanceof Map) && (map = (Map) params2) != null) {
                obj = map.get("awemeList");
            } else {
                obj = null;
            }
            if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null && !arrayList.isEmpty()) {
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next != null && (jSONString = FormatExtensionKtKt.toJSONString(next)) != null) {
                            Aweme aweme = (Aweme) GsonProvider.CC.get().getGson().fromJson(jSONString, Aweme.class);
                            AwemeService.LJIJI().LLIIIZ(aweme);
                            if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJ()) {
                                C13S7.LJIIJ(512000L, aweme);
                            }
                        }
                    }
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC807990Vg2.class));
                    ((InterfaceC807990Vg2) xBaseModelCreateXModel2).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.js.id.UpdateAwemeCacheListMethod", "handleAwemeList", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "client exception: " + e.getMessage(), null, 4, null);
                    return;
                }
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "aweme list is null or empty", null, 4, null);
            return;
        }
        if (Intrinsics.areEqual(operationType2, OperationType.DELETE.getValue())) {
            XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC807990Vg2.class));
            ((InterfaceC807990Vg2) xBaseModelCreateXModel3).setCode(1);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handle, 未定义操作: operation_type: ");
        sb4.append(params.getOperationType());
        ALog.e("UpdateAwemeCacheListMethod", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("operation_type: ");
        sb5.append(params.getOperationType());
        sb5.append(" undefine");
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb5), null, 4, null);
    }
}
