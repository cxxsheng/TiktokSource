package com.ss.android.ugc.aweme.property;

import X.InterfaceC1783460wOz;
import android.content.SharedPreferences;
import androidx.collection.RenamedArrayMap;
import com.google.common.base.Preconditions;

/* loaded from: classes30.dex */
public final class PropertyStore {
    public final SharedPreferences LIZ;
    public final RenamedArrayMap<String, Object> LIZIZ = new RenamedArrayMap<>();

    public enum PropertyType {
        Boolean,
        Integer,
        Long,
        Float,
        String
    }

    public PropertyStore(SharedPreferences sharedPreferences) {
        this.LIZ = sharedPreferences;
    }

    public final synchronized boolean LIZ(InterfaceC1783460wOz interfaceC1783460wOz) {
        return this.LIZ.contains(interfaceC1783460wOz.key());
    }

    public final synchronized String LJ(InterfaceC1783460wOz interfaceC1783460wOz) {
        boolean z;
        String string;
        if (interfaceC1783460wOz.type() == PropertyType.String) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        string = (String) this.LIZIZ.get(interfaceC1783460wOz.key());
        if (string == null) {
            interfaceC1783460wOz.supportPersist();
            string = this.LIZ.getString(interfaceC1783460wOz.key(), (String) interfaceC1783460wOz.defValue());
            this.LIZIZ.put(interfaceC1783460wOz.key(), string);
        }
        return string;
    }

    public final synchronized float LIZIZ(InterfaceC1783460wOz interfaceC1783460wOz) {
        boolean z;
        Float fValueOf;
        if (interfaceC1783460wOz.type() == PropertyType.Float) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        fValueOf = (Float) this.LIZIZ.get(interfaceC1783460wOz.key());
        if (fValueOf == null) {
            interfaceC1783460wOz.supportPersist();
            fValueOf = Float.valueOf(this.LIZ.getFloat(interfaceC1783460wOz.key(), ((Float) interfaceC1783460wOz.defValue()).floatValue()));
            this.LIZIZ.put(interfaceC1783460wOz.key(), fValueOf);
        }
        return fValueOf.floatValue();
    }

    public final synchronized int LIZJ(InterfaceC1783460wOz interfaceC1783460wOz) {
        boolean z;
        Integer numValueOf;
        if (interfaceC1783460wOz.type() == PropertyType.Integer) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        numValueOf = (Integer) this.LIZIZ.get(interfaceC1783460wOz.key());
        if (numValueOf == null) {
            interfaceC1783460wOz.supportPersist();
            numValueOf = Integer.valueOf(this.LIZ.getInt(interfaceC1783460wOz.key(), ((Integer) interfaceC1783460wOz.defValue()).intValue()));
            this.LIZIZ.put(interfaceC1783460wOz.key(), numValueOf);
        }
        return numValueOf.intValue();
    }

    public final synchronized long LIZLLL(InterfaceC1783460wOz interfaceC1783460wOz) {
        boolean z;
        Long lValueOf;
        if (interfaceC1783460wOz.type() == PropertyType.Long) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        lValueOf = (Long) this.LIZIZ.get(interfaceC1783460wOz.key());
        if (lValueOf == null) {
            interfaceC1783460wOz.supportPersist();
            lValueOf = Long.valueOf(this.LIZ.getLong(interfaceC1783460wOz.key(), ((Long) interfaceC1783460wOz.defValue()).longValue()));
            this.LIZIZ.put(interfaceC1783460wOz.key(), lValueOf);
        }
        return lValueOf.longValue();
    }

    public final synchronized void LJFF(InterfaceC1783460wOz interfaceC1783460wOz, boolean z) {
        boolean z2;
        Boolean bool;
        if (interfaceC1783460wOz.type() == PropertyType.Boolean) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        RenamedArrayMap<String, Object> renamedArrayMap = this.LIZIZ;
        String strKey = interfaceC1783460wOz.key();
        if (z) {
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        renamedArrayMap.put(strKey, bool);
        interfaceC1783460wOz.supportPersist();
        this.LIZ.edit().putBoolean(interfaceC1783460wOz.key(), z).apply();
    }

    public final synchronized void LJI(InterfaceC1783460wOz interfaceC1783460wOz, float f) {
        boolean z;
        if (interfaceC1783460wOz.type() == PropertyType.Float) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.LIZIZ.put(interfaceC1783460wOz.key(), Float.valueOf(f));
        interfaceC1783460wOz.supportPersist();
        this.LIZ.edit().putFloat(interfaceC1783460wOz.key(), f).apply();
    }

    public final synchronized void LJII(InterfaceC1783460wOz interfaceC1783460wOz, int i) {
        boolean z;
        if (interfaceC1783460wOz.type() == PropertyType.Integer) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.LIZIZ.put(interfaceC1783460wOz.key(), Integer.valueOf(i));
        interfaceC1783460wOz.supportPersist();
        this.LIZ.edit().putInt(interfaceC1783460wOz.key(), i).apply();
    }

    public final synchronized void LJIIIIZZ(InterfaceC1783460wOz interfaceC1783460wOz, long j) {
        boolean z;
        if (interfaceC1783460wOz.type() == PropertyType.Long) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.LIZIZ.put(interfaceC1783460wOz.key(), Long.valueOf(j));
        interfaceC1783460wOz.supportPersist();
        this.LIZ.edit().putLong(interfaceC1783460wOz.key(), j).apply();
    }

    public final synchronized void LJIIIZ(InterfaceC1783460wOz interfaceC1783460wOz, String str) {
        boolean z;
        if (interfaceC1783460wOz.type() == PropertyType.String) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.LIZIZ.put(interfaceC1783460wOz.key(), str);
        interfaceC1783460wOz.supportPersist();
        this.LIZ.edit().putString(interfaceC1783460wOz.key(), str).apply();
    }
}
