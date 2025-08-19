package com.ss.android.ugc.aweme.port.in;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import java.util.List;
import kotlin.Triple;

/* loaded from: classes11.dex */
public interface IPublishService {

    /* loaded from: classes38.dex */
    public interface IPublishDataContainer {

        /* renamed from: com.ss.android.ugc.aweme.port.in.IPublishService$IPublishDataContainer$-CC, reason: invalid class name */
        /* loaded from: classes11.dex */
        public final /* synthetic */ class CC {
            public static String $default$getCoverImagePath(IPublishDataContainer iPublishDataContainer) {
                return null;
            }

            public static int $default$getPublishType(IPublishDataContainer iPublishDataContainer) {
                return 0;
            }

            public static List $default$getTitleTags(IPublishDataContainer iPublishDataContainer) {
                return null;
            }

            public static String $default$getVideoPath(IPublishDataContainer iPublishDataContainer) {
                return "";
            }

            public static void $default$updateTitle(IPublishDataContainer iPublishDataContainer, String str) {
            }
        }

        int ZF();

        void addTopicToPublish(List<TopicData> list);

        String getCoverImagePath();

        String getEmbeddingUri();

        List<String> getFilePaths();

        List<Triple<String, String, String>> getImageInfo();

        int getItemType();

        String getPublishTitleString();

        int getPublishType();

        String getRecommendTagString();

        String getTitleTagString();

        List<TextExtraStruct> getTitleTags();

        String getVideoPath();

        String getZipUri();

        boolean hJ();

        double[] mg(String str);

        void updateTitle(String str);

        void xT();
    }
}
