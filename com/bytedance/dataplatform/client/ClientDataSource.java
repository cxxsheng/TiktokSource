package com.bytedance.dataplatform.client;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ClientDataSource<T> {
    public final String LIZ;
    public final double LIZIZ;
    public final ClientGroup<T>[] LIZJ;
    public final String LIZLLL;
    public final String[] LJ;
    public final List<Pair<String, Float>> LJFF = new ArrayList();

    public ClientDataSource(String str, double d, String str2, String[] strArr, ClientGroup<T>... clientGroupArr) {
        this.LIZ = str;
        this.LIZIZ = d;
        this.LIZLLL = str2;
        this.LJ = strArr;
        this.LIZJ = clientGroupArr;
        for (ClientGroup<T> clientGroup : clientGroupArr) {
            this.LJFF.add(new Pair<>(clientGroup.LIZ, Double.valueOf(clientGroup.LIZIZ)));
        }
    }
}
