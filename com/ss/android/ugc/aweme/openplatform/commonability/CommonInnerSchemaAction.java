package com.ss.android.ugc.aweme.openplatform.commonability;

import X.C535900KtF;
import X.C544600LHj;
import X.C544610LHk;
import X.C544720LHv;
import X.InterfaceC544550LHe;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class CommonInnerSchemaAction implements IRouteAction {
    public final String TAG = "CommonInnerSchemaAction";

    public final void mobEvent(Function1<? super EventJsonBuilder, Unit> function1) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (function1 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function1.invoke(eventJsonBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_common_inner_schema", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.commonability.CommonInnerSchemaAction", "com.ss.android.ugc.aweme.openplatform.commonability.CommonInnerSchemaAction", "mobEvent", "(Lkotlin/jvm/functions/Function1;)V", "0");
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, final String str, Bundle bundle) {
        Integer intOrNull;
        final Integer intOrNull2;
        if (bundle != null && context != null && str != null) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open url=");
            sb.append(str);
            C535900KtF.LJ(str2, StringBuilderCache.release(sb));
            String string = bundle.getString("common_type");
            if (string != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
                final int iIntValue = intOrNull.intValue();
                final String string2 = bundle.getString("client_key");
                if (string2 == null) {
                    return null;
                }
                String string3 = bundle.getString("ability_type");
                if (string3 != null) {
                    intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
                } else {
                    intOrNull2 = null;
                }
                C544600LHj c544600LHj = new C544600LHj();
                c544600LHj.LIZLLL = string2;
                c544600LHj.LIZIZ = iIntValue;
                C544720LHv c544720LHv = new C544720LHv();
                FromType fromType = FromType.SchemaInner;
                Intrinsics.checkNotNullParameter(fromType, "fromType");
                c544720LHv.LIZ = fromType;
                c544720LHv.LJII = intOrNull2;
                c544720LHv.LJIIIIZZ = str;
                c544720LHv.LIZIZ = bundle.getString("target_open_id");
                c544720LHv.LIZJ = bundle.getString("from_open_id");
                c544720LHv.LIZLLL = new InterfaceC544550LHe() { // from class: com.ss.android.ugc.aweme.openplatform.commonability.CommonInnerSchemaAction.open.2
                    @Override // X.InterfaceC544550LHe
                    public final void LIZ(final int i, final String str3, final JSONObject jSONObject) {
                        CommonInnerSchemaAction commonInnerSchemaAction = CommonInnerSchemaAction.this;
                        final String str4 = string2;
                        final int i2 = iIntValue;
                        final Integer num = intOrNull2;
                        final String str5 = str;
                        commonInnerSchemaAction.mobEvent(new Function1<EventJsonBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.commonability.CommonInnerSchemaAction$open$2$callback$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventJsonBuilder eventJsonBuilder) {
                                String strOptString;
                                EventJsonBuilder it = eventJsonBuilder;
                                Intrinsics.checkNotNullParameter(it, "it");
                                it.addValuePair("client_key", str4);
                                it.addValuePair("common_type", String.valueOf(i2));
                                it.addValuePair("ability_type", String.valueOf(num));
                                it.addValuePair("origin_schema", str5);
                                it.addValuePair("error_code", Integer.valueOf(i));
                                it.addValuePair("error_msg", str3);
                                JSONObject jSONObject2 = jSONObject;
                                String strOptString2 = null;
                                if (jSONObject2 != null) {
                                    strOptString = jSONObject2.optString("jump_schema");
                                } else {
                                    strOptString = null;
                                }
                                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                                    JSONObject jSONObject3 = jSONObject;
                                    if (jSONObject3 != null) {
                                        strOptString2 = jSONObject3.optString("jump_schema");
                                    }
                                    it.addValuePair("jump_schema", strOptString2);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
                C544610LHk.LIZ(context, c544720LHv.LIZ(), c544600LHj);
                return null;
            }
        }
        return null;
    }
}
