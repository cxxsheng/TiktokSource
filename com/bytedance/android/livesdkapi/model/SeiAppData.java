package com.bytedance.android.livesdkapi.model;

import X.C17G0;
import X.C21043217Gh;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class SeiAppData {

    @SerializedName("vendor")
    public String LIZ;

    @SerializedName(MicroConstants.Key.VERSION)
    public int LIZIZ;

    @SerializedName("ui_layout")
    public int LIZJ;

    @SerializedName("style")
    public int LIZLLL;

    @SerializedName("position_stash_status")
    public int LJ;

    @SerializedName("timestamp")
    public long LJFF;

    @SerializedName("channel_id")
    public String LJI;

    @SerializedName("grids")
    public List<SeiRegion> LJII;

    @SerializedName("count")
    public long LJIIIIZZ;

    @SerializedName("canvas")
    public C17G0 LJIIIZ;

    @SerializedName("sub_scene")
    public int LJIIJ;

    @SerializedName("event_params")
    public JSONObject LJIIJJI;

    @SerializedName("anchor_interact_info")
    public C21043217Gh LJIIL;

    @SerializedName("game_type")
    public int LJIILIIL;

    @SerializedName("mix_stream_type")
    public int LJIILJJIL;

    @SerializedName("stream_size")
    public StreamSize LJIILL;

    @SerializedName("game_full")
    public int LJIILLIIL;

    @SerializedName("game_full_v2")
    public int LJIIZILJ;

    @SerializedName("show_player")
    public String LJIJ;

    @SerializedName("sub_ui_layout")
    public int LJIJI;

    @SerializedName("ui_feature_list")
    public JSONArray LJIJJ;

    public final C21043217Gh LIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final JSONObject LJ() {
        return this.LJIIJJI;
    }

    public final List<SeiRegion> LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIJ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIJI;
    }

    public final long LJIIJ() {
        return this.LJFF;
    }

    public final JSONArray LJIIJJI() {
        return this.LJIJJ;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LIZIZ;
    }

    public int getGameFull() {
        return this.LJIILLIIL;
    }

    public int getGameFullV2() {
        return this.LJIIZILJ;
    }

    public int getGameMixStreamType() {
        return this.LJIILJJIL;
    }

    public int getGameType() {
        return this.LJIILIIL;
    }

    public int getPositionStashStatus() {
        return this.LJ;
    }

    public StreamSize getStreamSize() {
        return this.LJIILL;
    }

    public final C17G0 LIZIZ() {
        C17G0 c17g0 = this.LJIIIZ;
        if (c17g0 == null) {
            return new C17G0();
        }
        return c17g0;
    }

    public final void LJIILJJIL(C21043217Gh c21043217Gh) {
        this.LJIIL = c21043217Gh;
    }

    public final void LJIILL(C17G0 c17g0) {
        this.LJIIIZ = c17g0;
    }

    public final void LJIILLIIL(String str) {
        this.LJI = str;
    }

    @SerializedName("count")
    public final void LJIIZILJ(long j) {
        this.LJIIIIZZ = j;
    }

    public final void LJIJ(JSONObject jSONObject) {
        this.LJIIJJI = jSONObject;
    }

    @SerializedName("grids")
    public final void LJIJI(List<SeiRegion> list) {
        this.LJII = list;
    }

    public final void LJIJJ(int i) {
        this.LJ = i;
    }

    public final void LJIJJLI(String str) {
        this.LJIJ = str;
    }

    public final void LJIL(int i) {
        this.LIZLLL = i;
    }

    public final void LJJ(int i) {
        this.LJIIJ = i;
    }

    public final void LJJI(int i) {
        this.LJIJI = i;
    }

    @SerializedName("timestamp")
    public final void LJJIFFI(long j) {
        this.LJFF = j;
    }

    public final void LJJII(JSONArray jSONArray) {
        this.LJIJJ = jSONArray;
    }

    @SerializedName("ui_layout")
    public final void LJJIII(int i) {
        this.LIZJ = i;
    }

    @SerializedName("vendor")
    public final void LJJIIJ(String str) {
        this.LIZ = str;
    }

    @SerializedName(MicroConstants.Key.VERSION)
    public final void LJJIIJZLJL(int i) {
        this.LIZIZ = i;
    }

    public void setGameFull(int i) {
        this.LJIILLIIL = i;
    }

    public void setGameFullV2(int i) {
        this.LJIIZILJ = i;
    }

    public void setGameMixStreamType(int i) {
        this.LJIILJJIL = i;
    }

    public void setGameType(int i) {
        this.LJIILIIL = i;
    }

    public void setStreamSize(StreamSize streamSize) {
        this.LJIILL = streamSize;
    }
}
