package com.bytedance.android.livesdk.schema;

import X.C14R1;
import X.C14VG;
import X.C14VH;
import X.C14VI;
import X.C408601bd;
import X.C467980IGr;
import X.C489301oe;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.BasicTestSchemaModel;
import com.bytedance.android.livesdkapi.test.TestActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class BasicTestActionHandler implements IBaseSchemaHandler<BasicTestSchemaModel> {
    public static final C14VI Companion = new Object() { // from class: X.14VI
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_basic_test");
        }
        return false;
    }

    private final void handleListTestMock(BasicTestSchemaModel basicTestSchemaModel) {
        String funcParams;
        Pair pair;
        try {
            Type type = new TypeToken<C408601bd<C14R1>>() { // from class: X.0zzN
            }.getType();
            Gson gson = new Gson();
            if (basicTestSchemaModel == null) {
                funcParams = null;
            } else {
                funcParams = basicTestSchemaModel.getFuncParams();
            }
            for (C14R1 c14r1 : ((C408601bd) gson.fromJson(funcParams, type)).LIZ()) {
                if (Intrinsics.areEqual(c14r1.LIZ(), "Live_setting")) {
                    TestActionHandler testActionHandler = ((ILiveSdkProjectModeService) ServiceManager.LJIIJ(ILiveSdkProjectModeService.class)).getTestActionHandler("/mock/setting/");
                    Bundle bundle = new Bundle();
                    bundle.putString("test_action_id", "/mock/setting/");
                    bundle.putString("setting_name", c14r1.LIZIZ());
                    bundle.putString("type", c14r1.LIZJ());
                    bundle.putString("value", c14r1.LIZLLL());
                    pair = TuplesKt.to(testActionHandler, bundle);
                } else {
                    pair = TuplesKt.to(null, null);
                }
                TestActionHandler testActionHandler2 = (TestActionHandler) pair.getFirst();
                Bundle bundle2 = (Bundle) pair.getSecond();
                if (testActionHandler2 != null) {
                    testActionHandler2.handle(bundle2, AFLambdaS399S0000000_41.get$arr$(8));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.bas34", "hlitesmoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void handleApiTestMock(BasicTestSchemaModel basicTestSchemaModel) {
        String funcAction;
        String funcParams;
        List listLIZ;
        String funcAction2;
        String strRelease;
        String strLIZJ;
        boolean zBooleanValue;
        Boolean funcEnable;
        try {
            TestActionHandler testActionHandler = ((ILiveSdkProjectModeService) ServiceManager.LJIIJ(ILiveSdkProjectModeService.class)).getTestActionHandler("/mock/api/");
            if (basicTestSchemaModel != null) {
                funcAction = basicTestSchemaModel.getFuncAction();
            } else {
                funcAction = null;
            }
            if (Intrinsics.areEqual(funcAction, "reset")) {
                listLIZ = CollectionsKt__CollectionsKt.mutableListOf(1000);
            } else if (Intrinsics.areEqual(funcAction, "remove")) {
                listLIZ = ((C489301oe) new Gson().fromJson(basicTestSchemaModel.getFuncParams(), new TypeToken<C489301oe<String>>() { // from class: X.1001
                }.getType())).LIZ();
            } else {
                Type type = new TypeToken<C489301oe<C14VG>>() { // from class: X.1002
                }.getType();
                Gson gson = new Gson();
                if (basicTestSchemaModel == null) {
                    funcParams = null;
                } else {
                    funcParams = basicTestSchemaModel.getFuncParams();
                }
                listLIZ = ((C489301oe) gson.fromJson(funcParams, type)).LIZ();
            }
            for (Object obj : listLIZ) {
                Bundle bundle = new Bundle();
                if (basicTestSchemaModel != null) {
                    funcAction2 = basicTestSchemaModel.getFuncAction();
                } else {
                    funcAction2 = null;
                }
                bundle.putString("test_action", funcAction2);
                bundle.putString("test_action_id", "/mock/api/");
                if (obj instanceof C14VG) {
                    bundle.putString("test_data_url", ((C14VG) obj).LIZLLL());
                    if (!StringsKt__StringsJVMKt.startsWith$default(((C14VG) obj).LIZJ(), "/webcast", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("/webcast");
                        sb.append(((C14VG) obj).LIZJ());
                        strLIZJ = StringBuilderCache.release(sb);
                    } else {
                        strLIZJ = ((C14VG) obj).LIZJ();
                    }
                    bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZJ);
                    bundle.putString("mock_type", ((C14VG) obj).LIZ());
                    if (basicTestSchemaModel != null && (funcEnable = basicTestSchemaModel.getFuncEnable()) != null) {
                        zBooleanValue = funcEnable.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    bundle.putBoolean("enable", zBooleanValue);
                    bundle.putString("use_dialog", String.valueOf(((C14VG) obj).LJ()));
                } else if (obj instanceof String) {
                    if (!StringsKt__StringsJVMKt.startsWith$default((String) obj, "/webcast", false, 2, null)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("/webcast");
                        sb2.append((String) obj);
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        strRelease = (String) obj;
                    }
                    bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strRelease);
                }
                if (testActionHandler != null) {
                    testActionHandler.handle(bundle, AFLambdaS399S0000000_41.get$arr$(7));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.bas34", "hapitesmoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [X.0IGr] */
    private final void handleMessageTestMock(BasicTestSchemaModel basicTestSchemaModel) {
        String funcAction;
        String funcParams;
        List listLIZ;
        String funcParams2;
        String funcAction2;
        try {
            TestActionHandler testActionHandler = ((ILiveSdkProjectModeService) ServiceManager.LJIIJ(ILiveSdkProjectModeService.class)).getTestActionHandler("/mock/message/");
            if (basicTestSchemaModel != null) {
                funcAction = basicTestSchemaModel.getFuncAction();
            } else {
                funcAction = null;
            }
            if (Intrinsics.areEqual(funcAction, "reset")) {
                final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(1000);
                listLIZ = new Object(listMutableListOf) { // from class: X.0IGr

                    @SerializedName("message_list")
                    public final List<T> LIZ;

                    public final List<T> LIZ() {
                        return this.LIZ;
                    }

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("MessageMockList:%s", this.LIZ);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(listMutableListOf, "messageList");
                        this.LIZ = listMutableListOf;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C467980IGr)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C467980IGr) obj).LIZ}, new Object[]{this.LIZ});
                    }
                }.LIZ();
            } else if (Intrinsics.areEqual(funcAction, "remove")) {
                Type type = new TypeToken<C467980IGr<String>>() { // from class: X.1003
                }.getType();
                Gson gson = new Gson();
                if (basicTestSchemaModel == null) {
                    funcParams2 = null;
                } else {
                    funcParams2 = basicTestSchemaModel.getFuncParams();
                }
                listLIZ = ((C467980IGr) gson.fromJson(funcParams2, type)).LIZ();
            } else {
                Type type2 = new TypeToken<C467980IGr<C14VH>>() { // from class: X.1004
                }.getType();
                Gson gson2 = new Gson();
                if (basicTestSchemaModel == null) {
                    funcParams = null;
                } else {
                    funcParams = basicTestSchemaModel.getFuncParams();
                }
                listLIZ = ((C467980IGr) gson2.fromJson(funcParams, type2)).LIZ();
            }
            for (Object obj : listLIZ) {
                Bundle bundle = new Bundle();
                if (basicTestSchemaModel != null) {
                    funcAction2 = basicTestSchemaModel.getFuncAction();
                } else {
                    funcAction2 = null;
                }
                bundle.putString("test_action", funcAction2);
                bundle.putString("test_action_id", "/mock/message/");
                if (obj instanceof String) {
                    bundle.putString("message_name", (String) obj);
                } else if (obj instanceof C14VH) {
                    bundle.putString("message_name", ((C14VH) obj).LIZJ());
                    bundle.putString("test_data_url", ((C14VH) obj).LIZIZ());
                    bundle.putString("test_data", ((C14VH) obj).LJ());
                    bundle.putString("effect_immediately", String.valueOf(((C14VH) obj).LIZ()));
                }
                if (testActionHandler != null) {
                    testActionHandler.handle(bundle, AFLambdaS399S0000000_41.get$arr$(9));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.bas34", "hmetesmoc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, BasicTestSchemaModel basicTestSchemaModel) {
        if (context == null || basicTestSchemaModel == null) {
            return false;
        }
        String funcType = basicTestSchemaModel.getFuncType();
        if (funcType != null) {
            int iHashCode = funcType.hashCode();
            if (iHashCode != 96794) {
                if (iHashCode != 954925063) {
                    if (iHashCode == 1557304883 && funcType.equals("mock_list")) {
                        handleListTestMock(basicTestSchemaModel);
                        return true;
                    }
                } else if (funcType.equals("message")) {
                    handleMessageTestMock(basicTestSchemaModel);
                    return true;
                }
            } else if (funcType.equals("api")) {
                handleApiTestMock(basicTestSchemaModel);
                return true;
            }
        }
        ToastUtil.centerToast("当前测试类型不支持");
        return true;
    }
}
