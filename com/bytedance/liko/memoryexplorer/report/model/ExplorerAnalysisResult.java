package com.bytedance.liko.memoryexplorer.report.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class ExplorerAnalysisResult {
    public String type = "memory_explorer";
    public List<ResultLeakNode> object_node = new ArrayList();
    public List<ResultLeakNode> activity_node = new ArrayList();
    public List<ResultLeakNode> bitmap_node = new ArrayList();
    public List<ResultLeakNode> instance_count_node = new ArrayList();

    public static class InstanceTraces {
        public int instance_count;
        public List<InstanceTraces> instance_traces = new ArrayList();
        public String objectId;
        public String object_class;
        public double retained_heap_size;
        public double shallow_heap_size;
    }

    public static class ObjectRefs {
        public String objectId;
        public List<ObjectRefs> object_refs = new ArrayList();
        public String ref_class;
        public String ref_name;
        public double retained_heap_size;
        public double shallow_heap_size;
    }

    public static class ResultBigObjectNode extends ResultLeakNode {
        public ObjectRefs object_ref = new ObjectRefs();
    }

    public static class ResultBitmapNode extends ResultLeakNode {
        public int height;
        public String url;
        public int width;
    }

    public static class ResultClassNode extends ResultLeakNode {
        public int instance_count;
        public List<InstanceTraces> instance_traces = new ArrayList();
    }

    public static class ResultLeakNode {
        public String objectId;
        public String object_class;
        public String object_trace;
        public double retained_heap_size;
        public double shallow_heap_size;
    }
}
