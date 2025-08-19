package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC399540Fen;
import X.InterfaceC405140Fnp;
import X.InterfaceC405160Fnr;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ContainerJsonDeserializer;
import com.ss.android.ugc.aweme.discover.model.AdDefaultSearchStruct;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.AwemeRawAdJsonAdapterFactory;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class AdDefaultSearchStruct implements Serializable, InterfaceC399540Fen, InterfaceC405140Fnp {
    public static Map commonModel$factory = new HashMap();
    public static final long serialVersionUID = 1;

    @SerializedName("ad_data")
    @JsonAdapter(AwemeRawAdJsonAdapterFactory.class)
    public AwemeRawAd adData;

    @SerializedName("default_word")
    public String defaultWord;

    @SerializedName("position")
    public int position;

    @SerializedName("search_word")
    public String searchWord;

    @JsonAdapter(ContainerJsonDeserializer.class)
    public Map<String, Object> commonModel$container = new ConcurrentHashMap();
    public AtomicBoolean isInitContainer = new AtomicBoolean();

    static {
        commonModel$factory.put("adData", new InterfaceC405160Fnr<AdDefaultSearchStruct>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAd$AdDefaultSearchStruct$Field$Dispatcher
            @Override // X.InterfaceC405160Fnr
            public final AwemeRawAd LIZ(Object obj, String str) {
                AdDefaultSearchStruct adDefaultSearchStruct = (AdDefaultSearchStruct) obj;
                if (str.equals("adData")) {
                    return adDefaultSearchStruct.adData;
                }
                return null;
            }
        });
    }

    @Override // X.InterfaceC405140Fnp
    public Map<String, Object> getCommonModelFactory() {
        return commonModel$factory;
    }

    @Override // X.InterfaceC405140Fnp
    public Map<String, Object> getContainer() {
        return this.commonModel$container;
    }

    @Override // X.InterfaceC405140Fnp
    public boolean isInitContainer() {
        return this.isInitContainer.get();
    }

    @Override // X.InterfaceC405140Fnp
    public void setContainer(Map<String, Object> map) {
        this.commonModel$container = map;
    }

    @Override // X.InterfaceC405140Fnp
    public void setInitContainer() {
        this.isInitContainer.compareAndSet(false, true);
    }

    public String getDefaultWord() {
        return this.defaultWord;
    }

    public int getPosition() {
        return this.position;
    }

    public String getSearchWord() {
        return this.searchWord;
    }
}
