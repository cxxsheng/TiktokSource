package com.bytedance.dataplatform;

import X.C05ZP;
import X.C1270520j3f;
import X.InterfaceC1415105Za;
import X.InterfaceC1415205Zb;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dataplatform.panel.ExperimentActivity;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes23.dex */
public class ExperimentPanelDataManager implements InterfaceC1415205Zb {
    public static volatile ExperimentPanelDataManager singleton;
    public volatile Application application;
    public volatile C1270520j3f experimentCache;
    public boolean experimentPanelEnable;
    public volatile LocalABCache localABCache;
    public volatile ISerializationService serializeService;
    public volatile ISettings settings;
    public List<Pair<String, Set<ExperimentEntity>>> experimentEntityMaps = new ArrayList();
    public List<Pair<String, InterfaceC1415105Za>> extraFragments = new ArrayList();

    public boolean isExperimentPanelEnable() {
        return this.experimentPanelEnable;
    }

    public void clearExperiment() {
        getLocalABCache().clear();
    }

    public void clearAppData() {
        getLocalABCache().clearAppData(this.application);
    }

    public static ExperimentPanelDataManager getInstance() {
        if (singleton == null) {
            synchronized (ExperimentPanelDataManager.class) {
                if (singleton == null) {
                    singleton = new ExperimentPanelDataManager();
                }
            }
        }
        return singleton;
    }

    private synchronized LocalABCache getLocalABCache() {
        if (this.localABCache == null) {
            this.localABCache = LocalABCache.get(this.application, "SP_EXPERIMENT_PANEL_CACHE");
        }
        return this.localABCache;
    }

    public List<Pair<String, Fragment>> getExperimentsFragment() {
        ArrayList arrayList = new ArrayList();
        for (Pair<String, Set<ExperimentEntity>> pair : this.experimentEntityMaps) {
            Object obj = pair.first;
            Set<ExperimentEntity> set = (Set) pair.second;
            C05ZP c05zp = new C05ZP();
            c05zp.c = set;
            arrayList.add(new Pair(obj, c05zp));
        }
        for (Pair<String, InterfaceC1415105Za> pair2 : this.extraFragments) {
            arrayList.add(new Pair(pair2.first, ((InterfaceC1415105Za) pair2.second).create()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1415205Zb
    public void enableExperimentPanel(boolean z) {
        this.experimentPanelEnable = z;
    }

    public String object2Json(Object obj) {
        return this.serializeService.object2Json(obj);
    }

    @Override // X.InterfaceC1415205Zb
    public void show(Context context) {
        Intent intent = new Intent(context, (Class<?>) ExperimentActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public Object getExperimentEntityValue(ExperimentEntity experimentEntity) {
        String string = getLocalABCache().getString(experimentEntity.getKey(), null);
        if (!TextUtils.isEmpty(string)) {
            return parseObject(string, experimentEntity.getType());
        }
        Object objIg = this.settings.ig(experimentEntity.getKey(), experimentEntity.getType());
        if (objIg != null) {
            return objIg;
        }
        Object objLIZIZ = this.experimentCache.LIZIZ(experimentEntity.getKey(), experimentEntity.getType(), false, false);
        if (objLIZIZ != null) {
            return objLIZIZ;
        }
        Object objLIZ = this.experimentCache.LIZ(experimentEntity.getKey(), experimentEntity.getClientDataSource(), false);
        if (objLIZ != null) {
            return objLIZ;
        }
        return experimentEntity.getDefaultValue();
    }

    public CharSequence getDescription(ExperimentEntity experimentEntity) {
        String strObject2Json;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "[ ");
        int length = spannableStringBuilder.length();
        String string = getLocalABCache().getString(experimentEntity.getKey(), null);
        if (!TextUtils.isEmpty(string)) {
            spannableStringBuilder.append((CharSequence) " local:").append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), length, spannableStringBuilder.length(), 33);
        } else {
            Object objIg = this.settings.ig(experimentEntity.getKey(), experimentEntity.getType());
            if (objIg != null) {
                spannableStringBuilder.append((CharSequence) " settings:").append((CharSequence) this.serializeService.object2Json(objIg));
            } else {
                Object objLIZIZ = this.experimentCache.LIZIZ(experimentEntity.getKey(), experimentEntity.getType(), false, false);
                if (objLIZIZ != null) {
                    spannableStringBuilder.append((CharSequence) " ab server:").append((CharSequence) this.serializeService.object2Json(objLIZIZ));
                } else {
                    Object objLIZ = this.experimentCache.LIZ(experimentEntity.getKey(), experimentEntity.getClientDataSource(), false);
                    if (objLIZ != null) {
                        spannableStringBuilder.append((CharSequence) "ab client:").append((CharSequence) this.serializeService.object2Json(objLIZ));
                    } else {
                        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " default:");
                        if (experimentEntity.getDefaultValue() == null) {
                            strObject2Json = "null";
                        } else {
                            strObject2Json = this.serializeService.object2Json(experimentEntity.getDefaultValue());
                        }
                        spannableStringBuilderAppend.append((CharSequence) strObject2Json);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), length, spannableStringBuilder.length(), 33);
                    }
                }
            }
        }
        spannableStringBuilder.append((CharSequence) " ]");
        String strLIZJ = ExperimentManager.LIZJ(experimentEntity.getKey());
        if (!TextUtils.isEmpty(strLIZJ)) {
            spannableStringBuilder.append((CharSequence) "\nexposureInfo:").append((CharSequence) strLIZJ);
        }
        if (!TextUtils.isEmpty(experimentEntity.getDescription())) {
            spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) experimentEntity.getDescription());
        }
        String[] option = experimentEntity.getOption();
        if (option != null) {
            for (String str : option) {
                if (!TextUtils.isEmpty(str)) {
                    spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) str);
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(String str, Type type) {
        if (type == String.class) {
            return str;
        }
        return (T) this.serializeService.parseObject(str, type);
    }

    @Override // X.InterfaceC1415205Zb
    public <T> T getPanalValue(String str, Type type) {
        if (!this.experimentPanelEnable) {
            return null;
        }
        String string = getLocalABCache().getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (T) parseObject(string, type);
    }

    public void updateLocal(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            getLocalABCache().remove(str);
        } else {
            getLocalABCache().putString(str, str2);
        }
    }

    @Override // X.InterfaceC1415205Zb
    public void add(String str, Set<ExperimentEntity> set) {
        Set hashSet = null;
        for (Pair<String, Set<ExperimentEntity>> pair : this.experimentEntityMaps) {
            if (TextUtils.equals((CharSequence) pair.first, str)) {
                hashSet = (Set) pair.second;
            }
        }
        if (hashSet == null) {
            hashSet = new HashSet();
            this.experimentEntityMaps.add(new Pair<>(str, hashSet));
        }
        hashSet.addAll(set);
    }

    public void addSingleFragment(String str, InterfaceC1415105Za interfaceC1415105Za) {
        Iterator<Pair<String, InterfaceC1415105Za>> it = this.extraFragments.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((CharSequence) it.next().first, str)) {
                return;
            }
        }
        this.extraFragments.add(new Pair<>(str, interfaceC1415105Za));
    }

    public static boolean filter(ExperimentEntity experimentEntity, String str) {
        String lowerCase;
        if (str == null) {
            lowerCase = "";
        } else {
            lowerCase = str.trim().toLowerCase();
        }
        if (experimentEntity.getKey().contains(lowerCase) || experimentEntity.getDescription().contains(lowerCase)) {
            return true;
        }
        if (experimentEntity.getOption() != null) {
            for (String str2 : experimentEntity.getOption()) {
                if (!TextUtils.isEmpty(str2) && str2.contains(lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1415205Zb
    public void init(Application application, ISettings iSettings, ISerializationService iSerializationService, C1270520j3f c1270520j3f) {
        this.application = application;
        this.serializeService = iSerializationService;
        this.settings = iSettings;
        this.experimentCache = c1270520j3f;
        if (this.experimentPanelEnable) {
            getLocalABCache();
        }
    }
}
