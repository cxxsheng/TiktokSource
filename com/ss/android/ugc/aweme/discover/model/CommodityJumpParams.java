package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CommodityJumpParams {
    public Aweme aweme;
    public String btm;
    public String gid;
    public String liveEnterMethod;
    public JSONObject searchParams;

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final String LIZIZ() {
        return this.btm;
    }

    public final String LIZJ() {
        return this.gid;
    }

    public final String LIZLLL() {
        return this.liveEnterMethod;
    }

    public final JSONObject LJ() {
        return this.searchParams;
    }

    public final void LJFF(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void LJI(String str) {
        this.btm = str;
    }

    public final void LJII(String str) {
        this.gid = str;
    }

    public final void LJIIIIZZ(String str) {
        this.liveEnterMethod = str;
    }

    public final void LJIIIZ(JSONObject jSONObject) {
        this.searchParams = jSONObject;
    }
}
