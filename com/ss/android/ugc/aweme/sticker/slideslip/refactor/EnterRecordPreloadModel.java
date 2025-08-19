package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class EnterRecordPreloadModel {
    public static final Companion Companion = new Companion();
    public static final Keva repo = Keva.getRepo("RecordEffectPreference");

    @SerializedName("max_record_day")
    public int maxRecordDay = 5;

    @SerializedName("min_record_day")
    public int minRecordDay = 2;

    @SerializedName("preload_invoke_threshold")
    public float preloadInvokeThreshold = 0.6f;

    @SerializedName("preload_size")
    public int preloadSize;

    public final int getMaxRecordDay() {
        return this.maxRecordDay;
    }

    public final int getMinRecordDay() {
        return this.minRecordDay;
    }

    public final float getPreloadInvokeThreshold() {
        return this.preloadInvokeThreshold;
    }

    public final int getPreloadSize() {
        return this.preloadSize;
    }

    public final void setMaxRecordDay(int i) {
        this.maxRecordDay = i;
    }

    public final void setMinRecordDay(int i) {
        this.minRecordDay = i;
    }

    public final void setPreloadInvokeThreshold(float f) {
        this.preloadInvokeThreshold = f;
    }

    public final void setPreloadSize(int i) {
        this.preloadSize = i;
    }

    public static final class Companion {
        public static void LIZ(EnterRecordPreloadModel model) {
            List arrayList;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.getPreloadSize() <= 0) {
                return;
            }
            LIZIZ(model);
            Keva keva = EnterRecordPreloadModel.repo;
            String string = keva.getString("CLICK_HISTORY", "");
            if (string == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.isEmpty()) {
                arrayList.set(arrayList.size() - 1, ProfileManager.VERSION);
                keva.storeString("CLICK_HISTORY", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }

        public static void LIZIZ(EnterRecordPreloadModel model) {
            List arrayList;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(model, "model");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = EnterRecordPreloadModel.repo;
            long j = keva.getLong("LAST_OPEN_DATE", 0L);
            if ((jCurrentTimeMillis - j) / 86400000 > 0 || j == 0) {
                keva.storeLong("LAST_OPEN_DATE", jCurrentTimeMillis);
                String string = keva.getString("CLICK_HISTORY", "");
                if (string == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
                    arrayList = new ArrayList();
                }
                CollectionsKt__MutableCollectionsKt.removeAll(arrayList, (Function1) AFLambdaS353S0000000_1.get$arr$(424));
                arrayList.add("0");
                while (arrayList.size() > model.getMaxRecordDay()) {
                    arrayList.remove(0);
                }
                EnterRecordPreloadModel.repo.storeString("CLICK_HISTORY", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }
    }
}
