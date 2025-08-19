package com.ut.mini;

import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.q;
import com.alibaba.a.b.e.a;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTHitBuilders {

    public static class UTControlHitBuilder extends UTHitBuilder {
        public UTControlHitBuilder(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Control name can not be empty.");
            }
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            if (TextUtils.isEmpty(currentPageName)) {
                throw new IllegalArgumentException("Please call in at PageAppear and PageDisAppear.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentPageName);
            sb.append("_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            super.setProperty("_field_page", currentPageName);
            super.setProperty("_field_event_id", "2101");
            super.setProperty("_field_arg1", strRelease);
        }

        public UTControlHitBuilder(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("Control name can not be empty.");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Page name can not be empty.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            super.setProperty("_field_page", str);
            super.setProperty("_field_event_id", "2101");
            super.setProperty("_field_arg1", strRelease);
        }
    }

    public static class UTCustomHitBuilder extends UTHitBuilder {
        public UTCustomHitBuilder(String str) {
            if (!TextUtils.isEmpty(str)) {
                super.setProperty("_field_arg1", str);
            }
            super.setProperty("_field_event_id", "19999");
            super.setProperty("_field_arg3", "0");
        }

        @Override // com.ut.mini.UTHitBuilders.UTHitBuilder
        public Map<String, String> build() {
            Map<String, String> mapBuild = super.build();
            if (mapBuild == null) {
                return mapBuild;
            }
            a aVar = a.PAGE;
            String str = mapBuild.get(aVar.toString());
            a aVar2 = a.ARG1;
            String str2 = mapBuild.get(aVar2.toString());
            if (str2 == null) {
                return mapBuild;
            }
            mapBuild.remove(aVar2.toString());
            mapBuild.remove(aVar.toString());
            Map<String, String> mapA = q.a(mapBuild);
            mapA.put(aVar2.toString(), str2);
            mapA.put(aVar.toString(), str);
            return mapA;
        }

        public UTCustomHitBuilder setDurationOnEvent(long j) {
            if (j < 0) {
                j = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(j);
            super.setProperty("_field_arg3", StringBuilderCache.release(sb));
            return this;
        }

        public UTCustomHitBuilder setEventPage(String str) {
            if (!TextUtils.isEmpty(str)) {
                super.setProperty("_field_page", str);
            }
            return this;
        }
    }

    public static class UTHitBuilder {
        public Map<String, String> y;

        public UTHitBuilder() {
            HashMap map = new HashMap();
            this.y = map;
            if (map.containsKey("_field_page")) {
                return;
            }
            this.y.put("_field_page", "UT");
        }

        public static boolean a(Map<String, String> map) {
            String str;
            if (map == null) {
                return true;
            }
            if (map.containsKey(null)) {
                map.remove(null);
            }
            if (map.containsKey("")) {
                map.remove("");
            }
            if (map.containsKey(a.PAGE.toString())) {
                str = "IlleaglePropertyKey(PAGE) is setted when you call the method setProperty or setProperties ,please use another key to replace it!";
            } else if (map.containsKey(a.EVENTID.toString())) {
                str = "IlleaglePropertyKey(EVENTID) is setted when you call the method setProperty or setProperties ,please use another key to replace it!";
            } else if (map.containsKey(a.ARG1.toString())) {
                str = "IlleaglePropertyKey(ARG1) is setted when you call the method setProperty or setProperties ,please use another key to replace it!";
            } else if (map.containsKey(a.ARG2.toString())) {
                str = "IlleaglePropertyKey(ARG2) is setted when you call the method setProperty or setProperties ,please use another key to replace it!";
            } else {
                if (!map.containsKey(a.ARG3.toString())) {
                    return true;
                }
                str = "IlleaglePropertyKey(ARG3) is setted when you call the method setProperty or setProperties ,please use another key to replace it!";
            }
            i.a("checkIlleagleProperty", str);
            return false;
        }

        public static void d(Map<String, String> map) {
            if (map != null) {
                if (map.containsKey("_field_page")) {
                    String str = map.get("_field_page");
                    map.remove("_field_page");
                    map.put(a.PAGE.toString(), str);
                }
                if (map.containsKey("_field_arg1")) {
                    String str2 = map.get("_field_arg1");
                    map.remove("_field_arg1");
                    map.put(a.ARG1.toString(), str2);
                }
                if (map.containsKey("_field_arg2")) {
                    String str3 = map.get("_field_arg2");
                    map.remove("_field_arg2");
                    map.put(a.ARG2.toString(), str3);
                }
                if (map.containsKey("_field_arg3")) {
                    String str4 = map.get("_field_arg3");
                    map.remove("_field_arg3");
                    map.put(a.ARG3.toString(), str4);
                }
                if (map.containsKey("_field_args")) {
                    String str5 = map.get("_field_args");
                    map.remove("_field_args");
                    map.put(a.ARGS.toString(), str5);
                }
                if (map.containsKey("_field_event_id")) {
                    String str6 = map.get("_field_event_id");
                    map.remove("_field_event_id");
                    map.put(a.EVENTID.toString(), str6);
                }
            }
        }

        public static void e(Map<String, String> map) {
            if (map != null) {
                a aVar = a.PAGE;
                if (map.containsKey(aVar.toString())) {
                    map.remove(aVar.toString());
                }
                a aVar2 = a.EVENTID;
                if (map.containsKey(aVar2.toString())) {
                    map.remove(aVar2.toString());
                }
                a aVar3 = a.ARG1;
                if (map.containsKey(aVar3.toString())) {
                    map.remove(aVar3.toString());
                }
                a aVar4 = a.ARG2;
                if (map.containsKey(aVar4.toString())) {
                    map.remove(aVar4.toString());
                }
                a aVar5 = a.ARG3;
                if (map.containsKey(aVar5.toString())) {
                    map.remove(aVar5.toString());
                }
                a aVar6 = a.ARGS;
                if (map.containsKey(aVar6.toString())) {
                    map.remove(aVar6.toString());
                }
            }
        }

        public Map<String, String> build() {
            HashMap map = new HashMap();
            map.putAll(this.y);
            if (!a(map)) {
                return null;
            }
            e(map);
            d(map);
            if (map.containsKey(a.EVENTID.toString())) {
                return map;
            }
            return null;
        }

        public String getProperty(String str) {
            if (str == null || !this.y.containsKey(str)) {
                return null;
            }
            return this.y.get(str);
        }

        public UTHitBuilder setProperties(Map<String, String> map) {
            if (map != null) {
                this.y.putAll(map);
            }
            return this;
        }

        public UTHitBuilder setProperty(String str, String str2) {
            if (TextUtils.isEmpty(str) || str2 == null) {
                i.a("setProperty", "key is null or key is empty or value is null,please check it!");
                return this;
            }
            if (this.y.containsKey(str)) {
                this.y.remove(str);
            }
            this.y.put(str, str2);
            return this;
        }
    }

    public static class UTPageHitBuilder extends UTHitBuilder {
        public UTPageHitBuilder(String str) {
            if (!TextUtils.isEmpty(str)) {
                super.setProperty("_field_page", str);
            }
            super.setProperty("_field_event_id", "2001");
            super.setProperty("_field_arg3", "0");
        }

        public UTPageHitBuilder setDurationOnPage(long j) {
            if (j < 0) {
                j = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(j);
            super.setProperty("_field_arg3", StringBuilderCache.release(sb));
            return this;
        }

        public UTPageHitBuilder setReferPage(String str) {
            if (!TextUtils.isEmpty(str)) {
                super.setProperty("_field_arg1", str);
            }
            return this;
        }
    }
}
