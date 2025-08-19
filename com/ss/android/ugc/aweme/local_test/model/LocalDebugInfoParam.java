package com.ss.android.ugc.aweme.local_test.model;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LocalDebugInfoParam {
    public static final Companion Companion = new Companion();
    public List<Pair<String, String>> kvList;
    public ArrayList<String> liveDataList;
    public HashMap<String, String> map;
    public Pair<String, String> pair;
    public Object target;
    public int type;
    public ViewModel viewModel;
    public String str = "";
    public String className = "";
    public String viewModelName = "";

    @JvmStatic
    public static final void addInfo(LocalDebugInfoParam localDebugInfoParam, String str, String str2) {
        Companion.addInfo(localDebugInfoParam, str, str2);
    }

    @JvmStatic
    public static final void addInfo(LocalDebugInfoParam localDebugInfoParam, String str, String str2, boolean z) {
        Companion.addInfo(localDebugInfoParam, str, str2, z);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildList(List<Pair<String, String>> list) {
        return Companion.buildList(list);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildMap(HashMap<String, String> map) {
        return Companion.buildMap(map);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildObject(Object obj) {
        return Companion.buildObject(obj);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildSingleList(List<String> list) {
        return Companion.buildSingleList(list);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildString(String str) {
        return Companion.buildString(str);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildString(String str, String str2) {
        return Companion.buildString(str, str2);
    }

    @JvmStatic
    public static final LocalDebugInfoParam buildViewModel(ViewModel viewModel, ArrayList<String> arrayList) {
        return Companion.buildViewModel(viewModel, arrayList);
    }

    public static final class Companion {
        private final boolean isLocalTest() {
            return false;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildString(String str) {
            return buildString(str, "local_debug_info");
        }

        @JvmStatic
        public final LocalDebugInfoParam buildList(List<Pair<String, String>> list) {
            if (list != null && !list.isEmpty() && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                localDebugInfoParam.setKvList(list);
                localDebugInfoParam.setType(2);
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildMap(HashMap<String, String> map) {
            if (map != null && !map.isEmpty() && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                localDebugInfoParam.setMap(map);
                localDebugInfoParam.setType(3);
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildObject(Object obj) {
            if (obj != null && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                localDebugInfoParam.setTarget(obj);
                String name = obj.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                localDebugInfoParam.setClassName(name);
                localDebugInfoParam.setType(4);
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildSingleList(List<String> list) {
            if (list != null && !list.isEmpty() && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(TuplesKt.to("local_debug_info", it.next()));
                }
                localDebugInfoParam.setKvList(arrayList);
                localDebugInfoParam.setType(2);
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildString(String str, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (str != null && str.length() != 0 && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                localDebugInfoParam.setType(1);
                localDebugInfoParam.setPair(TuplesKt.to(key, str));
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final LocalDebugInfoParam buildViewModel(ViewModel viewModel, ArrayList<String> arrayList) {
            if (viewModel != null && arrayList != null && !arrayList.isEmpty() && isLocalTest()) {
                LocalDebugInfoParam localDebugInfoParam = new LocalDebugInfoParam();
                localDebugInfoParam.setViewModel(viewModel);
                String name = viewModel.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                localDebugInfoParam.setViewModelName(name);
                localDebugInfoParam.setLiveDataList(arrayList);
                localDebugInfoParam.setType(5);
                return localDebugInfoParam;
            }
            return null;
        }

        @JvmStatic
        public final void addInfo(LocalDebugInfoParam localDebugInfoParam, String page, String tab) {
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(tab, "tab");
            addInfo(localDebugInfoParam, page, tab, true);
        }

        @JvmStatic
        public final void addInfo(LocalDebugInfoParam localDebugInfoParam, String page, String tab, boolean z) {
            LocalTestApi localTestApi;
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(tab, "tab");
            if (localDebugInfoParam != null && (localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)) != null) {
                if (z) {
                    localTestApi.clearTabDebugInfoList(page, tab);
                }
                ArrayList<LocalDebugInfoParam> tabDebugInfoList = localTestApi.getTabDebugInfoList(page, tab);
                if (tabDebugInfoList != null) {
                    tabDebugInfoList.add(localDebugInfoParam);
                }
            }
        }
    }

    public final String getClassName() {
        return this.className;
    }

    public final List<Pair<String, String>> getKvList() {
        return this.kvList;
    }

    public final ArrayList<String> getLiveDataList() {
        return this.liveDataList;
    }

    public final HashMap<String, String> getMap() {
        return this.map;
    }

    public final Pair<String, String> getPair() {
        return this.pair;
    }

    public final String getStr() {
        return this.str;
    }

    public final Object getTarget() {
        return this.target;
    }

    public final int getType() {
        return this.type;
    }

    public final ViewModel getViewModel() {
        return this.viewModel;
    }

    public final String getViewModelName() {
        return this.viewModelName;
    }

    public final void setKvList(List<Pair<String, String>> list) {
        this.kvList = list;
    }

    public final void setLiveDataList(ArrayList<String> arrayList) {
        this.liveDataList = arrayList;
    }

    public final void setMap(HashMap<String, String> map) {
        this.map = map;
    }

    public final void setPair(Pair<String, String> pair) {
        this.pair = pair;
    }

    public final void setTarget(Object obj) {
        this.target = obj;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setViewModel(ViewModel viewModel) {
        this.viewModel = viewModel;
    }

    public final void setClassName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.className = str;
    }

    public final void setStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.str = str;
    }

    public final void setViewModelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewModelName = str;
    }

    public final void addTo(String page, String tab, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(tab, "tab");
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null) {
            if (z) {
                localTestApi.clearTabDebugInfoList(page, tab);
            }
            ArrayList<LocalDebugInfoParam> tabDebugInfoList = localTestApi.getTabDebugInfoList(page, tab);
            if (tabDebugInfoList != null) {
                tabDebugInfoList.add(this);
            }
        }
    }
}
