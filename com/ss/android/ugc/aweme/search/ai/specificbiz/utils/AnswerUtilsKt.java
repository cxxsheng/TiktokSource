package com.ss.android.ugc.aweme.search.ai.specificbiz.utils;

import X.C090400Fn;
import X.C1207320hPj;
import X.InterfaceC1204960hLv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class AnswerUtilsKt {
    public static final boolean LJIIIIZZ(FeedStructModel feedStructModel) {
        String cardTypeName;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null) {
            cardTypeName = renderInfoItem.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        return LJIIIZ(cardTypeName);
    }

    public static final boolean LJIIIZ(String str) {
        if (!Intrinsics.areEqual(str, "ai_chat_message") && !Intrinsics.areEqual(str, "ai_chat_message_lynx") && !Intrinsics.areEqual(str, "douyin_smart_canvas")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(JsonObject jsonObject) {
        Object objCreateFailure;
        if (jsonObject == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(jsonObject.getAsJsonObject("display").get("is_end").getAsBoolean());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.ut.ans1", "chdis1isend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final FeedStructModel LJ(FeedStructModel feedStructModel) {
        while (feedStructModel != null && feedStructModel.m1036getParent() != null) {
            FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
            if (feedStructModelM1036getParent != null && LJII(feedStructModelM1036getParent)) {
                return feedStructModel.m1036getParent();
            }
            feedStructModel = feedStructModel.m1036getParent();
        }
        return null;
    }

    public static final String LJFF(FeedStructModel feedStructModel) {
        Object data;
        Object data2;
        C1207320hPj c1207320hPj;
        BusinessDataItem businessDataItem;
        InterfaceC1204960hLv interfaceC1204960hLv;
        String strObtainFoldId;
        BusinessDataItem businessDataItem2;
        if (feedStructModel != null && (businessDataItem2 = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem2.getData();
        } else {
            data = null;
        }
        if ((data instanceof InterfaceC1204960hLv) && (interfaceC1204960hLv = (InterfaceC1204960hLv) data) != null && (strObtainFoldId = interfaceC1204960hLv.obtainFoldId()) != null) {
            return strObtainFoldId;
        }
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data2 = businessDataItem.getData();
        } else {
            data2 = null;
        }
        if (!(data2 instanceof C1207320hPj) || (c1207320hPj = (C1207320hPj) data2) == null) {
            return null;
        }
        return c1207320hPj.getFoldId();
    }

    public static final Integer LJI(FeedStructModel feedStructModel) {
        while (feedStructModel != null && feedStructModel.m1036getParent() != null) {
            FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
            if (feedStructModelM1036getParent != null && LJII(feedStructModelM1036getParent)) {
                return feedStructModel.getIndexInParent();
            }
            feedStructModel = feedStructModel.m1036getParent();
        }
        return null;
    }

    public static final boolean LJII(FeedStructModel feedStructModel) {
        Object data;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        FusionCardData fusionCardData = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof FusionCardData) {
            fusionCardData = (FusionCardData) data;
        }
        if (fusionCardData == null) {
            return false;
        }
        if (!Intrinsics.areEqual(fusionCardData.getCardTypeName(), "ai_chat_integration") && !Intrinsics.areEqual(fusionCardData.getAlaSrc(), "ai_chat_integration")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(JsonObject jsonObject) {
        Object objCreateFailure;
        boolean z = false;
        if (jsonObject == null) {
            return false;
        }
        try {
            boolean asBoolean = jsonObject.getAsJsonObject("display").get("is_end").getAsBoolean();
            JsonArray asJsonArray = jsonObject.getAsJsonObject("display").getAsJsonArray("generation_spans");
            if (asJsonArray != null && LIZLLL(asJsonArray, (AnswerUtilsKt$checkIsGenerateContent$1$hasContent$1) new Function1<JsonElement, Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt$checkIsGenerateContent$1$hasContent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(JsonElement jsonElement) {
                    Object objCreateFailure2;
                    boolean z2;
                    JsonElement span = jsonElement;
                    Intrinsics.checkNotNullParameter(span, "span");
                    try {
                        if (span.getAsJsonObject().get("type").getAsInt() != 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objCreateFailure2 = Boolean.valueOf(z2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.ut.AnswerUtilsKt$checkIsGenerateContent$1$hasContent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = bool;
                    }
                    return (Boolean) objCreateFailure2;
                }
            }) && !asBoolean) {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.ut.ans1", "checkIsGenerateContent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LJIIJJI(FeedStructModel feedStructModel) {
        Object data;
        InterfaceC1204960hLv interfaceC1204960hLv;
        C1207320hPj c1207320hPj;
        BusinessDataItem businessDataItem;
        BusinessDataItem businessDataItem2;
        Object data2 = null;
        if (feedStructModel != null && (businessDataItem2 = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem2.getData();
        } else {
            data = null;
        }
        if (data instanceof InterfaceC1204960hLv) {
            interfaceC1204960hLv = (InterfaceC1204960hLv) data;
        } else {
            interfaceC1204960hLv = null;
        }
        if (interfaceC1204960hLv == null || !Intrinsics.areEqual(interfaceC1204960hLv.checkIsFold(), Boolean.TRUE)) {
            if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                data2 = businessDataItem.getData();
            }
            if (!(data2 instanceof C1207320hPj) || (c1207320hPj = (C1207320hPj) data2) == null || !Intrinsics.areEqual(c1207320hPj.isFold(), Boolean.TRUE)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LJIIL(DynamicCardData dynamicCardData) {
        SearchCardUiInfo uiInfo;
        String schema;
        Intrinsics.checkNotNullParameter(dynamicCardData, "<this>");
        String str = C090400Fn.LIZ;
        if (str != null && (!StringsKt__StringsKt.isBlank(str)) && (schema = dynamicCardData.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) str, false, 2, (Object) null)) {
            return false;
        }
        if (LJIIIZ(dynamicCardData.getCardTypeName()) || Intrinsics.areEqual(dynamicCardData.getCardTypeName(), "ai_vision_question") || Intrinsics.areEqual(dynamicCardData.getCardTypeName(), "ai_chat_cot") || ((uiInfo = dynamicCardData.getUiInfo()) != null && uiInfo.isStreamCard())) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(JsonArray jsonArray, Function1<? super JsonElement, Boolean> action) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = jsonArray.size();
        for (int i = 0; i < size; i++) {
            JsonElement jsonElement = jsonArray.get(i);
            Intrinsics.checkNotNullExpressionValue(jsonElement, "get(...)");
            if (action.invoke(jsonElement).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIIJ(FeedStructModel feedStructModel, String ancestorId) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        Intrinsics.checkNotNullParameter(ancestorId, "ancestorId");
        for (FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent(); feedStructModelM1036getParent != null; feedStructModelM1036getParent = feedStructModelM1036getParent.m1036getParent()) {
            if (Intrinsics.areEqual(feedStructModelM1036getParent.getId(), ancestorId)) {
                return true;
            }
        }
        return false;
    }

    public static final void LJIILJJIL(FeedStructModel feedStructModel, boolean z) {
        Object data;
        BusinessDataItem businessDataItem;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof InterfaceC1204960hLv) {
            ((InterfaceC1204960hLv) data).updateIsFold(z);
        } else {
            if (!(data instanceof C1207320hPj)) {
                return;
            }
            ((C1207320hPj) data).updateIsFold(z);
        }
    }

    public static final boolean LIZ(JsonObject jsonObject, final boolean z) {
        Object objCreateFailure;
        if (jsonObject == null) {
            return false;
        }
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonObject("display").getAsJsonArray("generation_spans");
            if (asJsonArray != null) {
                objCreateFailure = Boolean.valueOf(LIZLLL(asJsonArray, new Function1<JsonElement, Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt$checkDisplayHasContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.google.gson.JsonElement r10) {
                        /*
                            r9 = this;
                            com.google.gson.JsonElement r10 = (com.google.gson.JsonElement) r10
                            java.lang.String r0 = "span"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            boolean r8 = r2
                            com.google.gson.JsonObject r1 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = "type"
                            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Le4
                            int r7 = r0.getAsInt()     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r4 = "content"
                            r1 = 2
                            java.lang.String r2 = "getAsString(...)"
                            java.lang.String r3 = "text"
                            r6 = 1
                            r5 = 0
                            if (r7 == r1) goto L95
                            r0 = 11
                            if (r7 == r0) goto L71
                            r0 = 8
                            if (r7 == r0) goto L33
                            r0 = 9
                            if (r7 != r0) goto Lb3
                            goto Lb5
                        L33:
                            java.lang.Integer[] r1 = new java.lang.Integer[r1]     // Catch: java.lang.Throwable -> Le4
                            r0 = 13
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Le4
                            r1[r5] = r0     // Catch: java.lang.Throwable -> Le4
                            r0 = 14
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Le4
                            r1[r6] = r0     // Catch: java.lang.Throwable -> Le4
                            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r1)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r1 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = "rich_media_meta"
                            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r1 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            if (r1 == 0) goto L6f
                            java.lang.String r0 = "media_type"
                            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Le4
                            if (r0 == 0) goto L6f
                            int r0 = r0.getAsInt()     // Catch: java.lang.Throwable -> Le4
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Le4
                        L6a:
                            boolean r6 = kotlin.collections.CollectionsKt.contains(r2, r0)     // Catch: java.lang.Throwable -> Le4
                            goto Ldc
                        L6f:
                            r0 = 0
                            goto L6a
                        L71:
                            if (r8 == 0) goto Lb3
                            com.google.gson.JsonObject r1 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = "cot"
                            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonElement r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Le4
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Le4
                            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> Le4
                            r0 = r0 ^ 1
                            if (r0 == 0) goto Lb3
                            goto Ldc
                        L95:
                            com.google.gson.JsonObject r0 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonElement r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonElement r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Le4
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Le4
                            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> Le4
                            if (r0 != 0) goto Lb3
                            goto Ldc
                        Lb3:
                            r6 = 0
                            goto Ldc
                        Lb5:
                            com.google.gson.JsonObject r1 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = "ai_vision_solve_question_span"
                            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonElement r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> Le4
                            com.google.gson.JsonElement r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Le4
                            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Le4
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Le4
                            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> Le4
                            if (r0 != 0) goto Lb3
                        Ldc:
                            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> Le4
                            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> Le4
                            goto Lf7
                        Le4:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Throwable"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.sea.ai.specificbiz.ut.AnswerUtilsKt$checkDisplayHasContent$1$1"
                            java.lang.String r0 = "inv1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
                            kotlin.Result.m1866constructorimpl(r2)
                        Lf7:
                            java.lang.Boolean r1 = java.lang.Boolean.FALSE
                            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
                            if (r0 == 0) goto L100
                            r2 = r1
                        L100:
                            java.lang.Boolean r2 = (java.lang.Boolean) r2
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt$checkDisplayHasContent$1$1.invoke(java.lang.Object):java.lang.Object");
                    }
                }));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.ut.ans1", "chdis1hacon2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        Boolean bool2 = (Boolean) objCreateFailure;
        if (bool2 == null) {
            return false;
        }
        return bool2.booleanValue();
    }

    public static final void LJIILIIL(JsonObject jsonObject, StringBuilder stringBuilder) {
        Unit unit;
        int asInt;
        Object obj;
        Intrinsics.checkNotNullParameter(stringBuilder, "stringBuilder");
        if (jsonObject == null) {
            return;
        }
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonObject("display").getAsJsonArray("generation_spans");
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    try {
                        asInt = next.getAsJsonObject().get("type").getAsInt();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.ut.ans1", "pacon2fdis1fode", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (asInt != 2) {
                        if (asInt == 9) {
                            stringBuilder.append(next.getAsJsonObject().get("ai_vision_solve_question_span").getAsJsonObject().get("text").getAsJsonObject().get(MiPushMessage.KEY_CONTENT).getAsString());
                        } else {
                            obj = Unit.INSTANCE;
                            Result.m1866constructorimpl(obj);
                        }
                    } else {
                        stringBuilder.append(next.getAsJsonObject().get("text").getAsJsonObject().get(MiPushMessage.KEY_CONTENT).getAsString());
                    }
                    obj = stringBuilder;
                    Result.m1866constructorimpl(obj);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.specificbiz.ut.ans1", "pacon2fdis1fode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
