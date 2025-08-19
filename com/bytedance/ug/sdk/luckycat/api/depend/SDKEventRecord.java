package com.bytedance.ug.sdk.luckycat.api.depend;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SDKEventRecord {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZLLL;

    @SerializedName("alarm_minutes")
    public Integer LJ;

    @SerializedName("location")
    public String LJI;

    @SerializedName("all_day")
    public boolean LJII;

    @SerializedName("is_repeat")
    public boolean LJIIIZ;

    @SerializedName("scheduled_weekdays")
    public List<Integer> LJIIJ;

    @SerializedName("repeat_frequency")
    public String LJIIJJI;

    @SerializedName("repeat_interval")
    public Integer LJIIL;

    @SerializedName("repeat_count")
    public Integer LJIILIIL;

    @SerializedName("event_id")
    public String LJFF = "";

    @SerializedName("url")
    public String LJIIIIZZ = "";

    public final Integer LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final Integer LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final Integer LJIIIZ() {
        return this.LJIIL;
    }

    public final List<Integer> LJIIJ() {
        return this.LJIIJ;
    }

    public final long LJIIJJI() {
        return this.LIZ;
    }

    public final String LJIIL() {
        return this.LIZJ;
    }

    public final boolean LJIILIIL() {
        return this.LJIIIZ;
    }

    public final String toString() {
        Field[] declaredFields = SDKEventRecord.class.getDeclaredFields();
        Intrinsics.checkExpressionValueIsNotNull(declaredFields, "SDKEventRecord::class.java.declaredFields");
        return ArraysKt___ArraysKt.joinToString$default(declaredFields, (CharSequence) null, "EventRecord(", ")", 0, (CharSequence) null, new Function1<Field, String>() { // from class: com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord.toString.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Field field) throws SecurityException {
                Field it = field;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                it.setAccessible(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it.getName());
                sb.append('=');
                sb.append(it.get(SDKEventRecord.this));
                return StringBuilderCache.release(sb);
            }
        }, 25, (Object) null);
    }

    public final void LJIILJJIL(Integer num) {
        this.LJ = num;
    }

    public final void LJIILL(boolean z) {
        this.LJII = z;
    }

    public final void LJIILLIIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIZILJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIJ(long j) {
        this.LIZIZ = j;
    }

    public final void LJIJI(String str) {
        this.LJFF = str;
    }

    public final void LJIJJ(String str) {
        this.LJI = str;
    }

    public final void LJIJJLI(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJIL(Integer num) {
        this.LJIILIIL = num;
    }

    public final void LJJ(String str) {
        this.LJIIJJI = str;
    }

    public final void LJJI(Integer num) {
        this.LJIIL = num;
    }

    public final void LJJIFFI(List<Integer> list) {
        this.LJIIJ = list;
    }

    public final void LJJII(long j) {
        this.LIZ = j;
    }

    public final void LJJIII(String str) {
        this.LIZJ = str;
    }
}
