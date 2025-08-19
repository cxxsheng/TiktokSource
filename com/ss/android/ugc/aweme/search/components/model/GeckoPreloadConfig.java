package com.ss.android.ugc.aweme.search.components.model;

import X.C0G0D;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes20.dex */
public final class GeckoPreloadConfig implements Serializable {

    @SerializedName("gecko_channel")
    public List<GeckoPreloadChannel> geckoChannel = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("image")
    public List<GeckoPreloadImage> geckoImage = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("font")
    public final List<GeckoPreloadFont> geckoFont = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final List<GeckoPreloadVideo> geckoVideo = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("js")
    public final List<GeckoPreloadJs> geckoJs = CollectionsKt__CollectionsKt.emptyList();

    public final List<GeckoPreloadChannel> getGeckoChannel() {
        return this.geckoChannel;
    }

    public final List<GeckoPreloadFont> getGeckoFont() {
        return this.geckoFont;
    }

    public final List<GeckoPreloadImage> getGeckoImage() {
        return this.geckoImage;
    }

    public final List<GeckoPreloadJs> getGeckoJs() {
        return this.geckoJs;
    }

    public final List<GeckoPreloadVideo> getGeckoVideo() {
        return this.geckoVideo;
    }

    public final PreloadConfig toPreloadConfig() {
        ArrayList arrayList = new ArrayList();
        Iterator it = C0G0D.LIZ(this.geckoChannel).iterator();
        while (it.hasNext()) {
            arrayList.add(((GeckoPreloadChannel) it.next()).toPreloadGeckoChannelConfig());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = C0G0D.LIZ(this.geckoImage).iterator();
        while (it2.hasNext()) {
            arrayList2.add(((GeckoPreloadImage) it2.next()).toPreloadImageConfig());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = C0G0D.LIZ(this.geckoFont).iterator();
        while (it3.hasNext()) {
            arrayList3.add(((GeckoPreloadFont) it3.next()).toPreloadFontConfig());
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = C0G0D.LIZ(this.geckoVideo).iterator();
        while (it4.hasNext()) {
            arrayList4.add(((GeckoPreloadVideo) it4.next()).toPreloadVideoConfig());
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = C0G0D.LIZ(this.geckoJs).iterator();
        while (it5.hasNext()) {
            arrayList5.add(((GeckoPreloadJs) it5.next()).toPreloadJsConfig());
        }
        return new PreloadConfig(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    public final void setGeckoChannel(List<GeckoPreloadChannel> list) {
        this.geckoChannel = list;
    }

    public final void setGeckoImage(List<GeckoPreloadImage> list) {
        this.geckoImage = list;
    }
}
