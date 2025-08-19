package com.ss.android.ugc.aweme.feed.alien_card.ab;

import X.C0G0D;
import X.InterfaceC1675590tb0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_hot_card_control_business_configs")
/* loaded from: classes13.dex */
public final class FeedAlienCardControlBizSettings implements InterfaceC1675590tb0 {
    public static final FeedAlienCardControlBizSettings LIZ = new FeedAlienCardControlBizSettings();

    @Group(isDefault = true, value = "default")
    public static final ConfigMap LIZIZ = new ConfigMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(517));

    @Override // X.InterfaceC1675590tb0
    public final int LIZLLL(String str) {
        return 1;
    }

    public static final class ConfigValue {

        @SerializedName("time_hours_limit")
        public final float timeHoursLimit;

        @SerializedName("vv_limit")
        public final int vvLimit;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.vvLimit), Float.valueOf(this.timeHoursLimit)};
        }

        public final ConfigValue copy(int i, float f) {
            return new ConfigValue(i, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConfigValue) {
                return CheckNpe.checkEqual(((ConfigValue) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FeedAlienCardControlBizSettings$ConfigValue:%s,%s", getObjects());
        }

        public final float getTimeHoursLimit() {
            return this.timeHoursLimit;
        }

        public final int getVvLimit() {
            return this.vvLimit;
        }

        public ConfigValue() {
            this(5, 0.833f);
        }

        public ConfigValue(int i, float f) {
            this.vvLimit = i;
            this.timeHoursLimit = f;
        }
    }

    public static final class ConfigMap extends HashMap<String, ConfigValue> {
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, ConfigValue>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<String, ConfigValue>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<ConfigValue> getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<ConfigValue> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(ConfigValue configValue) {
            return super.containsValue((Object) configValue);
        }

        public /* bridge */ ConfigValue get(String str) {
            return (ConfigValue) super.get((Object) str);
        }

        public /* bridge */ ConfigValue remove(String str) {
            return (ConfigValue) super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return containsKey((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (!(obj instanceof ConfigValue)) {
                return false;
            }
            return containsValue((ConfigValue) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ ConfigValue remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ ConfigValue get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        public /* bridge */ ConfigValue getOrDefault(String str, ConfigValue configValue) {
            return (ConfigValue) super.getOrDefault((Object) str, (String) configValue);
        }

        public final /* bridge */ ConfigValue getOrDefault(Object obj, ConfigValue configValue) {
            if (!(obj instanceof String)) {
                return configValue;
            }
            return getOrDefault((String) obj, configValue);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (ConfigValue) obj2);
        }

        public /* bridge */ boolean remove(String str, ConfigValue configValue) {
            return super.remove((Object) str, (Object) configValue);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || !(obj2 instanceof ConfigValue)) {
                return false;
            }
            return remove((String) obj, (ConfigValue) obj2);
        }
    }

    public static ConfigMap LJI() {
        if (LocalTest.get().isCloseAlienCardControl()) {
            return LIZIZ;
        }
        return (ConfigMap) LIZJ.getValue();
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJ(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        return LJI().containsKey((Object) str2);
    }

    @Override // X.InterfaceC1675590tb0
    public final float LIZIZ(String str, String str2) {
        Float fValueOf;
        ConfigMap configMapLJI = LJI();
        if (str2 == null) {
            str2 = "";
        }
        ConfigValue configValue = (ConfigValue) configMapLJI.get((Object) str2);
        if (configValue != null) {
            fValueOf = Float.valueOf(configValue.getTimeHoursLimit());
        } else {
            fValueOf = null;
        }
        return C0G0D.LJFF(fValueOf);
    }

    @Override // X.InterfaceC1675590tb0
    public final int LIZJ(String str, String str2) {
        Integer numValueOf;
        ConfigMap configMapLJI = LJI();
        if (str2 == null) {
            str2 = "";
        }
        ConfigValue configValue = (ConfigValue) configMapLJI.get((Object) str2);
        if (configValue != null) {
            numValueOf = Integer.valueOf(configValue.getVvLimit());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LIZ(String str, String str2) {
        Float fValueOf;
        ConfigMap configMapLJI = LJI();
        if (str2 == null) {
            str2 = "";
        }
        ConfigValue configValue = (ConfigValue) configMapLJI.get((Object) str2);
        if (configValue != null) {
            fValueOf = Float.valueOf(configValue.getTimeHoursLimit());
        } else {
            fValueOf = null;
        }
        if (C0G0D.LJFF(fValueOf) > 0.0f) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1675590tb0
    public final boolean LJFF(String str, String str2) {
        Integer numValueOf;
        ConfigMap configMapLJI = LJI();
        if (str2 == null) {
            str2 = "";
        }
        ConfigValue configValue = (ConfigValue) configMapLJI.get((Object) str2);
        if (configValue != null) {
            numValueOf = Integer.valueOf(configValue.getVvLimit());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0) {
            return true;
        }
        return false;
    }
}
