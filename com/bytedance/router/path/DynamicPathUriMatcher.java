package com.bytedance.router.path;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class DynamicPathUriMatcher {
    public HostMatcher host;
    public final String mUrlPattern;
    public List<PathSegmentMatcher> paths = new ArrayList();
    public SchemaMatcher schema;

    private void init() {
        String str = this.mUrlPattern;
        if (str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        this.schema = new SchemaMatcher(uri.getScheme());
        this.host = new HostMatcher(uri.getHost());
        Iterator<String> it = uri.getPathSegments().iterator();
        while (it.hasNext()) {
            this.paths.add(new PathSegmentMatcher(it.next()));
        }
    }

    public DynamicPathUriMatcher(String str) {
        this.mUrlPattern = str;
        init();
    }

    private int getListSize(List<?> list) {
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public boolean match(String str, Map<String, String> map) {
        if (str == null || this.mUrlPattern == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!this.schema.match(uri.getScheme()) || !this.host.match(uri.getHost()) || !checkPathSegmentsMatch(uri.getPathSegments(), map)) {
            return false;
        }
        return true;
    }

    private boolean checkPathSegmentsMatch(List<String> list, Map<String, String> map) {
        int listSize = getListSize(list);
        if (listSize != getListSize(this.paths)) {
            return false;
        }
        if (listSize == 0) {
            return true;
        }
        for (int i = 0; i < this.paths.size(); i++) {
            PathSegmentMatcher pathSegmentMatcher = this.paths.get(i);
            String str = list.get(i);
            if (!pathSegmentMatcher.isDynamic()) {
                if (!pathSegmentMatcher.match(str)) {
                    return false;
                }
            } else {
                map.put(pathSegmentMatcher.getKey(), str);
            }
        }
        return true;
    }
}
