package com.ss.android.ugc.aweme.social.schemacheck;

import X.AbstractC2260361DSl;
import X.C2260371DSm;
import X.C2260381DSn;
import X.C2260391DSo;
import X.C2260401DSp;
import Y.AConsumerS128S0100000_41;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.creation.SchemaSafeCheck;
import com.ss.android.ugc.aweme.creation.SchemaValidCheck;
import com.ss.android.ugc.aweme.creation.UnsafeParamsData;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import com.ss.android.ugc.aweme.property.DebugCameraComposerValidCheckForceCloseSettings;
import com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.schemacheck.SchemaCheckApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S1110000_48;
import kotlin.jvm.internal.ALambdaS57S2100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class ComposerSafeCheckService implements IComposerSafeCheckService {
    public static final ComposerSafeCheckService LIZ = new ComposerSafeCheckService();

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService
    public final boolean needCheck() {
        SchemaSafeCheck schemaSafeCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaSafeCheck();
        if (schemaSafeCheck != null) {
            return Intrinsics.areEqual(schemaSafeCheck.getEnabled(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService
    public final void check(String str, String str2, Function0<Unit> callback) {
        AbstractC2260361DSl abstractC2260361DSl;
        AbstractC2260361DSl abstractC2260361DSl2;
        final int iIntValue;
        SchemaValidCheck schemaValidCheck;
        List<String> passShootWays;
        Intrinsics.checkNotNullParameter(callback, "callback");
        SchemaSafeCheck schemaSafeCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaSafeCheck();
        if (schemaSafeCheck != null && Intrinsics.areEqual(schemaSafeCheck.getEnabled(), Boolean.TRUE)) {
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "aweme://studio/create?enter_scan=1", false, 2, null)) {
                callback.invoke();
                return;
            }
            if (StringExtKt.isNotNullOrEmpty(str2) && (passShootWays = schemaSafeCheck.getPassShootWays()) != null && CollectionsKt___CollectionsKt.contains(passShootWays, str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shoot_way_pass(");
                sb.append(str2);
                sb.append(')');
                final String strRelease = StringBuilderCache.release(sb);
                abstractC2260361DSl = new AbstractC2260361DSl(strRelease) { // from class: X.1DSm
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0, "none", strRelease, "", "", "", 0);
                        Intrinsics.checkNotNullParameter(strRelease, "blockReason");
                    }
                };
            } else if (Uri.parse(str).getQueryParameterNames().contains("biz_info")) {
                abstractC2260361DSl = new AbstractC2260361DSl() { // from class: X.1DSq
                };
            } else {
                final String str3 = "no_match_rule";
                abstractC2260361DSl = new AbstractC2260361DSl(str3) { // from class: X.1DSm
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0, "none", str3, "", "", "", 0);
                        Intrinsics.checkNotNullParameter(str3, "blockReason");
                    }
                };
                List<UnsafeParamsData> unsafeParams = schemaSafeCheck.getUnsafeParams();
                if (unsafeParams != null) {
                    for (UnsafeParamsData unsafeParamsData : unsafeParams) {
                        final String key = unsafeParamsData.getKey();
                        if (key != null) {
                            if (!Intrinsics.areEqual(key, "match_all_params")) {
                                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) key, false, 2, (Object) null)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append('_');
                                    sb2.append(key);
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(key);
                                        sb3.append('_');
                                        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb3), false, 2, (Object) null)) {
                                        }
                                    }
                                }
                            }
                            String rule = unsafeParamsData.getRule();
                            if (rule == null) {
                                final String str4 = "error_config";
                                abstractC2260361DSl2 = new AbstractC2260361DSl(str4) { // from class: X.1DSm
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0, "none", str4, "", "", "", 0);
                                        Intrinsics.checkNotNullParameter(str4, "blockReason");
                                    }
                                };
                            } else if (StringsKt__StringsJVMKt.startsWith$default(rule, "notice", false, 2, null)) {
                                String strSubstring = rule.substring(StringsKt__StringsKt.indexOf$default((CharSequence) rule, "_", 0, false, 6, (Object) null) + 1, rule.length());
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                final String notice = unsafeParamsData.getNotice();
                                final String button = unsafeParamsData.getButton();
                                final String deadline = unsafeParamsData.getDeadline();
                                abstractC2260361DSl2 = new AbstractC2260361DSl(iIntValue, key, notice, button, deadline) { // from class: X.1DSp
                                    {
                                        Intrinsics.checkNotNullParameter(key, "blockReason");
                                    }
                                };
                            } else if (StringsKt__StringsJVMKt.startsWith$default(rule, "block", false, 2, null)) {
                                final String notice2 = unsafeParamsData.getNotice();
                                final String button2 = unsafeParamsData.getButton();
                                final String deadline2 = unsafeParamsData.getDeadline();
                                abstractC2260361DSl2 = new AbstractC2260361DSl(key, notice2, button2, deadline2) { // from class: X.1DSn
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2, "block", key, notice2, button2, deadline2, 0);
                                        Intrinsics.checkNotNullParameter(key, "blockReason");
                                    }
                                };
                            } else if (StringsKt__StringsJVMKt.startsWith$default(rule, "crash", false, 2, null)) {
                                final String notice3 = unsafeParamsData.getNotice();
                                final String button3 = unsafeParamsData.getButton();
                                final String deadline3 = unsafeParamsData.getDeadline();
                                abstractC2260361DSl2 = new AbstractC2260361DSl(key, notice3, button3, deadline3) { // from class: X.1DSo
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3, "crash", key, notice3, button3, deadline3, 0);
                                        Intrinsics.checkNotNullParameter(key, "blockReason");
                                    }
                                };
                            } else {
                                abstractC2260361DSl2 = new AbstractC2260361DSl(str3) { // from class: X.1DSm
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0, "none", str3, "", "", "", 0);
                                        Intrinsics.checkNotNullParameter(str3, "blockReason");
                                    }
                                };
                            }
                            int i = abstractC2260361DSl2.LIZJ;
                            int i2 = abstractC2260361DSl.LIZJ;
                            if (i > i2 || (i == i2 && abstractC2260361DSl2.LIZLLL > abstractC2260361DSl.LIZLLL)) {
                                abstractC2260361DSl = abstractC2260361DSl2;
                            }
                        }
                    }
                }
            }
            CreativeMonitorExperiment.LJII("creation_schema_safe_check_result", new ALambdaS57S2100000_48(str2, str, abstractC2260361DSl, 4));
            if (abstractC2260361DSl instanceof C2260401DSp) {
                callback.invoke();
                return;
            }
            if ((abstractC2260361DSl instanceof C2260381DSn) || (abstractC2260361DSl instanceof C2260391DSo)) {
                return;
            }
            if (Intrinsics.areEqual(abstractC2260361DSl, new AbstractC2260361DSl() { // from class: X.1DSq
            })) {
                ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(callback, (Function0<Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
                if (str != null && (schemaValidCheck = ComposerShootWayCheckerSettings.LIZ().getSchemaValidCheck()) != null && Intrinsics.areEqual(schemaValidCheck.getEnable(), Boolean.TRUE) && !((Boolean) DebugCameraComposerValidCheckForceCloseSettings.LIZ.getValue()).booleanValue()) {
                    if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                        ThreadExtensionKt.LIZLLL(500L, new ALambdaS35S1110000_48(true, (boolean) aLambdaS879S0100000_48, (Function0<Unit>) "当前无网络，请开网后重试", (String) 1));
                        return;
                    }
                    SchemaCheckApi.Companion.getClass();
                    SchemaCheckApi value = SchemaCheckApi.Companion.LIZIZ.getValue();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("schema", str);
                    value.check(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(aLambdaS879S0100000_48, (Function0<Unit>) 415), 55), new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(aLambdaS879S0100000_48, (Function0<Unit>) 416), 55));
                    return;
                }
                aLambdaS879S0100000_48.invoke();
                return;
            }
            if (abstractC2260361DSl instanceof C2260371DSm) {
                callback.invoke();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        callback.invoke();
    }
}
