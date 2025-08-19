package com.ss.android.ugc.dynamic.ecommerce.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.dynamic.ecommerce.core.DynamicEffectResourceCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DynamicEffectResourceCache implements Parcelable {
    public static final Parcelable.Creator<DynamicEffectResourceCache> CREATOR = new Parcelable.Creator<DynamicEffectResourceCache>() { // from class: X.0m8N
        @Override // android.os.Parcelable.Creator
        public final DynamicEffectResourceCache[] newArray(int i) {
            return new DynamicEffectResourceCache[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DynamicEffectResourceCache createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DynamicEffectResourceCache();
        }
    };
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(542));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(817));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1426));

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final boolean LIZIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (!((Map) this.b.getValue()).containsKey(effectId) && !((Keva) this.a.getValue()).contains(effectId)) {
            return false;
        }
        return true;
    }

    public final Effect LIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (((Map) this.b.getValue()).containsKey(effectId)) {
            return (Effect) ((Map) this.b.getValue()).get(effectId);
        }
        if (!((Keva) this.a.getValue()).contains(effectId)) {
            return null;
        }
        String string = ((Keva) this.a.getValue()).getString(effectId, "");
        Intrinsics.checkNotNull(string);
        if (string.length() <= 0) {
            return null;
        }
        Effect effect = (Effect) GsonProtectorUtils.fromJson((Gson) this.c.getValue(), string, Effect.class);
        ((Map) this.b.getValue()).put(effectId, effect);
        return effect;
    }

    public final void LIZJ(Effect effect, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        ((Map) this.b.getValue()).put(effectId, effect);
        ((Keva) this.a.getValue()).storeString(effectId, GsonProtectorUtils.toJson((Gson) this.c.getValue(), effect));
    }
}
