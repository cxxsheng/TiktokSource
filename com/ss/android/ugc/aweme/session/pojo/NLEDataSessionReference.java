package com.ss.android.ugc.aweme.session.pojo;

import X.C0CVE;
import X.C1279270jHm;
import X.InterfaceC732140Sgz;

/* loaded from: classes11.dex */
public interface NLEDataSessionReference {
    C0CVE dataSnapshot();

    C0CVE dataSnapshot(String str);

    String getNleData();

    void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz);

    void setNleData(String str);

    public class Delegate implements NLEDataSessionReference {
        public C0CVE model;
        public C1279270jHm session;

        @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
        public C0CVE dataSnapshot() {
            C1279270jHm c1279270jHm = this.session;
            return (C0CVE) c1279270jHm.LIZ(this.model, c1279270jHm.LJI);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
        public String getNleData() {
            return (String) this.session.LIZIZ(String.class, this.model.LIZ, "nleData");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
        public void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
            this.session.LIZLLL(this.model);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
        public C0CVE dataSnapshot(String str) {
            return (C0CVE) this.session.LIZ(this.model, str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
        public void setNleData(String str) {
            this.session.LJ(str, "nleData");
            this.model.LIZ = str;
        }

        public Delegate(C0CVE c0cve, C1279270jHm c1279270jHm) {
            this.model = c0cve;
            this.session = c1279270jHm;
        }
    }
}
