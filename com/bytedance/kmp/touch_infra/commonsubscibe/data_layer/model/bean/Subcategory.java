package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9F;
import X.C0F9I;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Subcategory {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJJI = {null, null, null, null, null, new ArrayListSerializer(C0F9I.LIZ), null, null, null, null, null};
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public ArrayList<SubscribeChannel> LJFF;
    public long LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;

    public static final class Companion {
        public final KSerializer<Subcategory> serializer() {
            return C0F9F.LIZ;
        }
    }

    public Subcategory() {
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Subcategory clone() {
        Subcategory subcategory = new Subcategory();
        subcategory.LIZ = this.LIZ;
        subcategory.LIZIZ = this.LIZIZ;
        subcategory.LIZJ = this.LIZJ;
        subcategory.LIZLLL = this.LIZLLL;
        subcategory.LJ = this.LJ;
        ArrayList<SubscribeChannel> arrayList = this.LJFF;
        if (arrayList != null) {
            ArrayList<SubscribeChannel> arrayList2 = new ArrayList<>();
            Iterator<SubscribeChannel> it = arrayList.iterator();
            while (it.hasNext()) {
                SubscribeChannel next = it.next();
                next.getClass();
                SubscribeChannel subscribeChannel = new SubscribeChannel();
                subscribeChannel.LIZ = next.LIZ;
                subscribeChannel.LIZIZ = next.LIZIZ;
                subscribeChannel.LIZJ = next.LIZJ;
                subscribeChannel.LIZLLL = next.LIZLLL;
                subscribeChannel.LJ = next.LJ;
                arrayList2.add(subscribeChannel);
            }
            subcategory.LJFF = arrayList2;
        }
        subcategory.LJI = this.LJI;
        subcategory.LJII = this.LJII;
        subcategory.LJIIIIZZ = this.LJIIIIZZ;
        subcategory.LJIIIZ = this.LJIIIZ;
        subcategory.LJIIJ = this.LJIIJ;
        return subcategory;
    }

    public Subcategory(int i, String str, String str2, String str3, boolean z, boolean z2, ArrayList arrayList, long j, String str4, int i2, String str5, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9F.LIZIZ);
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
            this.LIZLLL = false;
        } else {
            this.LIZLLL = z;
        }
        if ((i & 16) == 0) {
            this.LJ = false;
        } else {
            this.LJ = z2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = arrayList;
        }
        this.LJI = (i & 64) == 0 ? 0L : j;
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i2;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = 0;
        } else {
            this.LJIIJ = i3;
        }
    }
}
