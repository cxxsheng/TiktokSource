package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class RemoteMediaData implements Serializable {

    public static final class Images extends RemoteMediaData {
        public final List<ImageUrlStruct> urls;

        public final List<ImageUrlStruct> getUrls() {
            return this.urls;
        }

        public Images(List<ImageUrlStruct> urls) {
            Intrinsics.checkNotNullParameter(urls, "urls");
            this.urls = urls;
        }
    }

    public static final class Video extends RemoteMediaData {
        public final UrlModel url;

        public final UrlModel getUrl() {
            return this.url;
        }

        public Video(UrlModel url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }
    }
}
