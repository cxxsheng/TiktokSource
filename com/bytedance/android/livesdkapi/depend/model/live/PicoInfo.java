package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AF5;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260380A2f;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

@ProtoMessage("webcast.data.PicoInfo")
/* loaded from: classes51.dex */
public final class PicoInfo implements InterfaceC2508409lX {
    public static final C0AF5 Companion = new C0AF5();
    public static final InterfaceC21248117ym<PicoInfo> META;
    public static final InterfaceC21252217zR meta_client_live_type;
    public static final InterfaceC21252217zR meta_custom_info;
    public static final InterfaceC21252217zR meta_pico_create_scene;
    public static final InterfaceC21252217zR meta_pico_live_type;
    public static final InterfaceC21252217zR meta_pico_virtual_live_bg_image_digest;
    public static final InterfaceC21252217zR meta_pico_virtual_live_bg_image_uri;
    public static final InterfaceC21252217zR meta_pitch;
    public static final InterfaceC21252217zR meta_virtual_live_bg_images;

    @SerializedName("client_live_type")
    public int _clientLiveType;

    @SerializedName("custom_info")
    public String _customInfo;

    @SerializedName("pico_create_scene")
    public String _picoCreateScene;

    @SerializedName("pico_live_type")
    public int _picoLiveType;

    @SerializedName("pico_virtual_live_bg_image_digest")
    public String _picoVirtualLiveBgImageDigest;

    @SerializedName("pico_virtual_live_bg_image_uri")
    public String _picoVirtualLiveBgImageUri;

    @SerializedName("pitch")
    public double _pitch;

    @SerializedName("virtual_live_bg_images")
    public VirtualLiveBgImages _virtualLiveBgImages;
    public transient FlexDataNode dataNode;
    public boolean isInPreview;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final int getClientLiveType() {
        return this._clientLiveType;
    }

    public final String getCustomInfo() {
        return this._customInfo;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getPicoCreateScene() {
        return this._picoCreateScene;
    }

    public final int getPicoLiveType() {
        return this._picoLiveType;
    }

    public final String getPicoVirtualLiveBgImageDigest() {
        return this._picoVirtualLiveBgImageDigest;
    }

    public final String getPicoVirtualLiveBgImageUri() {
        return this._picoVirtualLiveBgImageUri;
    }

    public final double getPitch() {
        return this._pitch;
    }

    public final VirtualLiveBgImages getVirtualLiveBgImages() {
        return this._virtualLiveBgImages;
    }

    public final int get_clientLiveType() {
        return this._clientLiveType;
    }

    public final String get_customInfo() {
        return this._customInfo;
    }

    public final String get_picoCreateScene() {
        return this._picoCreateScene;
    }

    public final int get_picoLiveType() {
        return this._picoLiveType;
    }

    public final String get_picoVirtualLiveBgImageDigest() {
        return this._picoVirtualLiveBgImageDigest;
    }

    public final String get_picoVirtualLiveBgImageUri() {
        return this._picoVirtualLiveBgImageUri;
    }

    public final double get_pitch() {
        return this._pitch;
    }

    public final VirtualLiveBgImages get_virtualLiveBgImages() {
        return this._virtualLiveBgImages;
    }

    public final void setClientLiveType(int i) {
        this._clientLiveType = i;
    }

    public final void setCustomInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._customInfo = str;
    }

    public final void setPicoCreateScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._picoCreateScene = str;
    }

    public final void setPicoLiveType(int i) {
        this._picoLiveType = i;
    }

    public final void setPicoVirtualLiveBgImageDigest(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._picoVirtualLiveBgImageDigest = str;
    }

    public final void setPicoVirtualLiveBgImageUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._picoVirtualLiveBgImageUri = str;
    }

    public final void setPitch(double d) {
        this._pitch = d;
    }

    public final void setVirtualLiveBgImages(VirtualLiveBgImages virtualLiveBgImages) {
        this._virtualLiveBgImages = virtualLiveBgImages;
    }

    public final void set_clientLiveType(int i) {
        this._clientLiveType = i;
    }

    public final void set_customInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._customInfo = value;
    }

    public final void set_picoCreateScene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._picoCreateScene = value;
    }

    public final void set_picoLiveType(int i) {
        this._picoLiveType = i;
    }

    public final void set_picoVirtualLiveBgImageDigest(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._picoVirtualLiveBgImageDigest = value;
    }

    public final void set_picoVirtualLiveBgImageUri(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._picoVirtualLiveBgImageUri = value;
    }

    public final void set_pitch(double d) {
        this._pitch = d;
    }

    public final void set_virtualLiveBgImages(VirtualLiveBgImages virtualLiveBgImages) {
        this._virtualLiveBgImages = virtualLiveBgImages;
    }

    public final boolean isInPreview() {
        return this.isInPreview;
    }

    public PicoInfo() {
        this(-1, "", "", "", "", null, 0.0d, -1, false);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pico_live_type", 1, c0a2z, null);
        meta_pico_live_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pico_virtual_live_bg_image_uri", 2, c260390A2g, null);
        meta_pico_virtual_live_bg_image_uri = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pico_create_scene", 3, c260390A2g, null);
        meta_pico_create_scene = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("custom_info", 4, c260390A2g, null);
        meta_custom_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pico_virtual_live_bg_image_digest", 5, c260390A2g, null);
        meta_pico_virtual_live_bg_image_digest = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("virtual_live_bg_images", 6, new C21247617yh("webcast.data.PicoInfo.VirtualLiveBgImages"), AFLambdaS301S0000000_5.get$arr$(2612));
        meta_virtual_live_bg_images = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("pitch", 7, C260380A2f.LIZJ, null);
        meta_pitch = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("client_live_type", 8, c0a2z, null);
        meta_client_live_type = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk4, c21247917yk8, c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PicoInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PicoInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(PicoInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pico_live_type", getPicoLiveType());
        jSONObject.put("pico_virtual_live_bg_image_uri", getPicoVirtualLiveBgImageUri());
        jSONObject.put("pico_create_scene", getPicoCreateScene());
        jSONObject.put("custom_info", getCustomInfo());
        jSONObject.put("pico_virtual_live_bg_image_digest", getPicoVirtualLiveBgImageDigest());
        VirtualLiveBgImages virtualLiveBgImages = getVirtualLiveBgImages();
        if (virtualLiveBgImages != null) {
            JSONObject jSONObject2 = new JSONObject();
            ImageModel imageModel = virtualLiveBgImages.b;
            if (imageModel != null) {
                jSONObject2.put("original_image", ImageModel.toJsonString(imageModel));
            }
            jSONObject2.put("original_digest", virtualLiveBgImages.c);
            jSONObject2.put("is_upright", virtualLiveBgImages.d);
            List<? extends ImageModel> list = virtualLiveBgImages.e;
            if (!list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<? extends ImageModel> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(ImageModel.toJsonString(it.next()));
                }
                jSONObject2.put("converted_images", jSONArray);
            }
            List<ConvertedImage> list2 = virtualLiveBgImages.f;
            if (!list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                for (ConvertedImage convertedImage : list2) {
                    convertedImage.getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("quality", convertedImage.c);
                    ImageModel imageModel2 = convertedImage.d;
                    if (imageModel2 != null) {
                        jSONObject3.put("image", ImageModel.toJsonString(imageModel2));
                    }
                    jSONObject3.put("local_path", convertedImage.a);
                    jSONArray2.put(jSONObject3);
                }
                jSONObject2.put("converted_list", jSONArray2);
            }
            jSONObject.put("virtual_live_bg_images", jSONObject2);
        }
        jSONObject.put("pitch", getPitch());
        jSONObject.put("client_live_type", getClientLiveType());
        jSONObject.put("is_in_preview", this.isInPreview);
        return jSONObject;
    }

    public final void setInPreview(boolean z) {
        this.isInPreview = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PicoInfo(ProtoReader reader) {
        this(-1, "", "", "", "", null, 0.0d, -1, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public PicoInfo(int i, String picoVirtualLiveBgImageUri, String picoCreateScene, String customInfo, String picoVirtualLiveBgImageDigest, VirtualLiveBgImages virtualLiveBgImages, double d, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(picoVirtualLiveBgImageUri, "picoVirtualLiveBgImageUri");
        Intrinsics.checkNotNullParameter(picoCreateScene, "picoCreateScene");
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        Intrinsics.checkNotNullParameter(picoVirtualLiveBgImageDigest, "picoVirtualLiveBgImageDigest");
        this.isInPreview = z;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._picoLiveType = i;
        this._picoVirtualLiveBgImageUri = picoVirtualLiveBgImageUri;
        this._picoCreateScene = picoCreateScene;
        this._customInfo = customInfo;
        this._picoVirtualLiveBgImageDigest = picoVirtualLiveBgImageDigest;
        this._virtualLiveBgImages = virtualLiveBgImages;
        this._pitch = d;
        this._clientLiveType = i2;
    }
}
