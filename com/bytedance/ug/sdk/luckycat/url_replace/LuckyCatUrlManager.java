package com.bytedance.ug.sdk.luckycat.url_replace;

import O.O;
import X.C1155470g46;
import X.C1160410gC4;
import X.InterfaceC1152050fya;
import X.InterfaceC1155450g44;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.SettingsListener;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatUrlManager implements UgServiceListener<ILuckyDogService>, SettingsListener<JSONObject> {
    public static final LuckyCatUrlManager INSTANCE = new LuckyCatUrlManager();
    public static Map<String, UrlReplaceRule> ruleMap = new LinkedHashMap();

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReplaceType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[ReplaceType.FOREGROUND.ordinal()] = 1;
            iArr[ReplaceType.BACKGROUND.ordinal()] = 2;
            iArr[ReplaceType.FORCE.ordinal()] = 3;
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final /* synthetic */ void fail() {
        SettingsListener.CC.$default$fail(this);
    }

    public final void init() {
        initRules();
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService == null) {
            UgServiceMgr.addListener(ILuckyDogService.class, this);
        } else {
            iLuckyDogService.addSettingsListener(this, true);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public void update() {
        if (initRules()) {
            reloadPages();
        }
    }

    private final void reloadPages() {
        Set<String> setKeySet = ruleMap.keySet();
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                INSTANCE.tryReloadPage(ruleMap.get(it.next()));
            }
        }
    }

    private final boolean initRules() {
        String path;
        C1160410gC4.LIZJ("LuckyCatUrlManager", "initRules");
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        boolean z = false;
        if (iLuckyDogService == null) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "dog service is null");
            return false;
        }
        JSONObject jSONObject = iLuckyDogService.settings();
        if (jSONObject == null) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "dog settings is null");
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("fe_rules");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        }
        C1160410gC4.LIZJ("LuckyCatUrlManager", O.C("feConfig : ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        if (jSONObjectOptJSONObject == null) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "fe config is null");
            return false;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("url_replace_rules");
        if (jSONObjectOptJSONObject2 == null) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "url replace rules is null");
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("data_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            try {
                List<UrlReplaceRule> list = (List) new Gson().fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<List<? extends UrlReplaceRule>>() { // from class: com.bytedance.ug.sdk.luckycat.url_replace.LuckyCatUrlManager$initRules$rules$1
                }.getType());
                if (list != null) {
                    for (UrlReplaceRule urlReplaceRule : list) {
                        if (urlReplaceRule != null && urlReplaceRule.isValid() && (path = urlReplaceRule.getPath()) != null) {
                            UrlReplaceRule urlReplaceRule2 = ruleMap.get(path);
                            if (Intrinsics.areEqual(urlReplaceRule2, urlReplaceRule)) {
                                C1160410gC4.LIZJ("LuckyCatUrlManager", "rule repeat");
                            } else {
                                C1160410gC4.LIZJ("LuckyCatUrlManager", "old rule ".concat(String.valueOf(urlReplaceRule2)));
                                C1160410gC4.LIZJ("LuckyCatUrlManager", O.C("new rule ", urlReplaceRule.toString()));
                                ruleMap.put(path, urlReplaceRule);
                                C1160410gC4.LIZJ("LuckyCatUrlManager", "has changed");
                                z = true;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.url7.luc31", "inrul1", "java/lang/Throwable", ProfileManager.VERSION);
                C1160410gC4.LIZJ("LuckyCatUrlManager", Intrinsics.stringPlus(th.getMessage(), Log.getStackTraceString(th)));
            }
            return z;
        }
        C1160410gC4.LIZJ("LuckyCatUrlManager", "data list is null or empty");
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public void update(JSONObject jSONObject) {
        if (initRules()) {
            reloadPages();
        }
    }

    private final void tryReloadPage(UrlReplaceRule urlReplaceRule) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try reload page : ");
        if (urlReplaceRule != null) {
            string = urlReplaceRule.toString();
        } else {
            string = null;
        }
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "rule is null";
        }
        C1160410gC4.LIZJ("LuckyCatUrlManager", strRelease);
        if (urlReplaceRule == null) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "rule is null");
            return;
        }
        if (!urlReplaceRule.isValid()) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "rule is null or invalid");
            return;
        }
        if (urlReplaceRule.getReplaceType() == ReplaceType.NOT_INIT) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "rule is not init");
            return;
        }
        if (urlReplaceRule.getReplaceType() == ReplaceType.PAGE_VISIBLE) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "rule is page visible");
            return;
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LuckyCatContainerIDManager.LIZ).keySet());
        if (list.isEmpty()) {
            C1160410gC4.LIZJ("LuckyCatUrlManager", "container list is null");
            return;
        }
        for (String str : list) {
            if (TextUtils.isEmpty(str)) {
                C1160410gC4.LIZJ("LuckyCatUrlManager", "id is null");
            } else {
                InterfaceC1152050fya interfaceC1152050fyaLIZ = LuckyCatContainerIDManager.LIZ(str);
                if (interfaceC1152050fyaLIZ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("container view [");
                    sb2.append(str);
                    sb2.append("] is null");
                    C1160410gC4.LIZJ("LuckyCatUrlManager", StringBuilderCache.release(sb2));
                } else {
                    String currentUrl = interfaceC1152050fyaLIZ.getCurrentUrl();
                    if (!C1155470g46.LJIIIZ(currentUrl)) {
                        currentUrl = C1155470g46.LJFF(currentUrl);
                    }
                    if (TextUtils.isEmpty(currentUrl)) {
                        C1160410gC4.LIZJ("LuckyCatUrlManager", "url is null");
                    } else {
                        InterfaceC1155450g44 luckyCatView = interfaceC1152050fyaLIZ.getLuckyCatView();
                        if (luckyCatView == null) {
                            C1160410gC4.LIZJ("LuckyCatUrlManager", "lynxview is null");
                        } else {
                            Uri uri = Uri.parse(currentUrl);
                            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                            if (TextUtils.isEmpty(uri.getPath())) {
                                C1160410gC4.LIZJ("LuckyCatUrlManager", "path is null");
                            } else {
                                if (!Intrinsics.areEqual(r1, urlReplaceRule.getPath())) {
                                    return;
                                }
                                int i = WhenMappings.$EnumSwitchMapping$0[urlReplaceRule.getReplaceType().ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            C1160410gC4.LIZJ("LuckyCatUrlManager", "lynx url replace force");
                                            interfaceC1152050fyaLIZ.loadUrl(PageLoadReason.URL_REPLACE);
                                        }
                                    } else if (!luckyCatView.isShowing()) {
                                        C1160410gC4.LIZJ("LuckyCatUrlManager", "lynx url replace background");
                                        interfaceC1152050fyaLIZ.loadUrl(PageLoadReason.URL_REPLACE);
                                    }
                                } else if (luckyCatView.isShowing()) {
                                    C1160410gC4.LIZJ("LuckyCatUrlManager", "lynx url replace foreground");
                                    interfaceC1152050fyaLIZ.loadUrl(PageLoadReason.URL_REPLACE);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.service.UgServiceListener
    public /* bridge */ /* synthetic */ void serviceChange(Class cls, IUgService iUgService) {
        serviceChange((Class<ILuckyDogService>) cls, (ILuckyDogService) iUgService);
    }

    public void serviceChange(Class<ILuckyDogService> cls, ILuckyDogService iLuckyDogService) {
        if (iLuckyDogService == null) {
            return;
        }
        initRules();
        iLuckyDogService.addSettingsListener(this, true);
    }

    public final String getNewUrl(String str, boolean z) {
        String replacePath;
        C1160410gC4.LIZJ("LuckyCatUrlManager", "get new url");
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String path = uri.getPath();
            if (TextUtils.isEmpty(path)) {
                return str;
            }
            if (ruleMap.isEmpty()) {
                C1160410gC4.LIZJ("LuckyCatUrlManager", "try get rules");
                initRules();
            }
            UrlReplaceRule urlReplaceRule = ruleMap.get(path);
            ReplaceType replaceType = null;
            if (urlReplaceRule != null && (replacePath = urlReplaceRule.getReplacePath()) != null && replacePath.length() != 0) {
                if (z) {
                    UrlReplaceRule urlReplaceRule2 = ruleMap.get(path);
                    if (urlReplaceRule2 != null) {
                        replaceType = urlReplaceRule2.getReplaceType();
                    }
                    if (replaceType != ReplaceType.PAGE_VISIBLE) {
                        C1160410gC4.LIZJ("LuckyCatUrlManager", "not page visible");
                        return str;
                    }
                }
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.path(replacePath);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "builder.build().toString()");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("old url : ");
                sb.append(str);
                C1160410gC4.LIZJ("LuckyCatUrlManager", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("new url : ");
                sb2.append(string);
                C1160410gC4.LIZJ("LuckyCatUrlManager", StringBuilderCache.release(sb2));
                return string;
            }
            C1160410gC4.LIZJ("LuckyCatUrlManager", "new path is null or empty, return old url");
            return str;
        }
        return str;
    }
}
