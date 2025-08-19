package com.ss.android.ugc.aweme.miniluna.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMCheckMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public interface CheckApi2 {
    @POST("/luna/mcheck")
    Observable<NetMCheckMediaResponse> getMCheckTracksResponse(@Body NetMCheckRequestParams netMCheckRequestParams);

    public static final class NetMCheckRequestParams {

        @SerializedName("media_list")
        public final List<NetMedia> mediaList;

        @SerializedName(Scene.SCENE_SERVICE)
        public final int scene;

        public final NetMCheckRequestParams copy(List<NetMedia> list, int i) {
            return new NetMCheckRequestParams(list, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetMCheckRequestParams)) {
                return false;
            }
            NetMCheckRequestParams netMCheckRequestParams = (NetMCheckRequestParams) obj;
            return Intrinsics.areEqual(this.mediaList, netMCheckRequestParams.mediaList) && this.scene == netMCheckRequestParams.scene;
        }

        public int hashCode() {
            List<NetMedia> list = this.mediaList;
            return ((list == null ? 0 : list.hashCode()) * 31) + this.scene;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetMCheckRequestParams(mediaList=");
            sb.append(this.mediaList);
            sb.append(", scene=");
            sb.append(this.scene);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<NetMedia> getMediaList() {
            return this.mediaList;
        }

        public final int getScene() {
            return this.scene;
        }

        public NetMCheckRequestParams(List<NetMedia> list, int i) {
            this.mediaList = list;
            this.scene = i;
        }
    }
}
