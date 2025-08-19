package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9B;
import X.C0F9F;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ServiceAccount {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, null, new ArrayListSerializer(C0F9F.LIZ), null, null, null, null, null};
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public ArrayList<Subcategory> LIZLLL;
    public PermissionControl LJ;
    public long LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<ServiceAccount> serializer() {
            return C0F9B.LIZ;
        }
    }

    public ServiceAccount() {
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ServiceAccount clone() {
        PermissionControl permissionControlClone;
        ServiceAccount serviceAccount = new ServiceAccount();
        serviceAccount.LIZ = this.LIZ;
        serviceAccount.LIZIZ = this.LIZIZ;
        serviceAccount.LIZJ = this.LIZJ;
        ArrayList<Subcategory> arrayList = this.LIZLLL;
        if (arrayList != null) {
            ArrayList<Subcategory> arrayList2 = new ArrayList<>();
            Iterator<Subcategory> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().clone());
            }
            serviceAccount.LIZLLL = arrayList2;
        }
        PermissionControl permissionControl = this.LJ;
        if (permissionControl != null) {
            permissionControlClone = permissionControl.clone();
        } else {
            permissionControlClone = null;
        }
        serviceAccount.LJ = permissionControlClone;
        serviceAccount.LJFF = this.LJFF;
        serviceAccount.LJI = this.LJI;
        serviceAccount.LJII = this.LJII;
        serviceAccount.LJIIIIZZ = this.LJIIIIZZ;
        return serviceAccount;
    }

    public ServiceAccount(int i, String str, String str2, String str3, ArrayList arrayList, PermissionControl permissionControl, long j, String str4, int i2, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9B.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = arrayList;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = permissionControl;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = 0;
        } else {
            this.LJII = i2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i3;
        }
    }
}
