package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.data;

import java.util.List;

/* loaded from: classes9.dex */
public class MVAlgorithmConfigsWithMultiImage {
    public List<Algorithms> algorithms;
    public List<String> postFilters;
    public List<String> preFilters;

    public static class Algorithms {
        public String algorithmName;
        public float endTime;
        public List<String> imagPath;
        public boolean multiInput;
        public boolean needServerExcute;
        public List<Integer> outRid;
        public String paramJSON;
        public int resultType;
        public List<Integer> rid;
        public float startTime;
    }

    public enum MV_RESULT_OUT_TYPE {
        MV_RESULT_OUT_TYPE_IMAGE,
        MV_RESULT_OUT_TYPE_VIDEO,
        MV_RESULT_OUT_TYPE_IMAGE_AND_JSON,
        MV_RESULT_OUT_TYPE_VIDEO_AND_JSON,
        MV_RESULT_OUT_TYPE_JSON,
        MV_RESULT_OUT_TYPE_INVALID
    }

    public List<Algorithms> getAlgorithms() {
        return this.algorithms;
    }

    public List<String> getPostFilters() {
        return this.postFilters;
    }

    public List<String> getPreFilters() {
        return this.preFilters;
    }

    public void setAlgorithms(List<Algorithms> list) {
        this.algorithms = list;
    }

    public void setPostFilters(List<String> list) {
        this.postFilters = list;
    }

    public void setPreFilters(List<String> list) {
        this.preFilters = list;
    }
}
