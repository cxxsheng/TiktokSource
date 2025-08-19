package com.bytedance.user.engagement.common.settings;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C1987507ji;
import X.C446860HXl;
import X.C452980Hin;
import X.C453000Hip;
import X.C453010Hiq;
import X.C453020Hir;
import X.C453030His;
import X.C453040Hit;
import X.C453050Hiu;
import X.C453060Hiv;
import X.C453070Hiw;
import X.C453080Hix;
import X.C463410Hzc;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class OnlineSettings$$SettingImpl implements OnlineSettings {
    public final C0HCH LIZJ;
    public final C452980Hin LIZLLL;

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final long LIZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("request_settings_interval")) {
            return this.LIZJ.getLong("request_settings_interval");
        }
        return 3600000L;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final int LJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("default_xy_request_internal")) {
            return this.LIZJ.getInt("default_xy_request_internal");
        }
        return 3600;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final float LJJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("hw_search_failure_rate_threshold")) {
            return this.LIZJ.getFloat("hw_search_failure_rate_threshold");
        }
        return 0.9f;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final int LJJIJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("default_hw_search_request_internal")) {
            return this.LIZJ.getInt("default_hw_search_request_internal");
        }
        return 3600;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final boolean LJJJJZ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_icon_widget")) {
            return this.LIZJ.getBoolean("enable_icon_widget");
        }
        return false;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final int LJJLJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("hw_search_max_failed_cnt")) {
            return this.LIZJ.getInt("hw_search_max_failed_cnt");
        }
        return 3;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final long LJLIIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("widget_status_report_interval")) {
            return this.LIZJ.getLong("widget_status_report_interval");
        }
        return 86400000L;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final String LJLJLJ() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("refactor_build_remote_view_method")) {
            return this.LIZJ.getString("refactor_build_remote_view_method");
        }
        return "";
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final boolean LJLLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_hw_search_donation")) {
            return this.LIZJ.getBoolean("enable_hw_search_donation");
        }
        return false;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final long LLIIIL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("update_token_interval")) {
            return this.LIZJ.getLong("update_token_interval");
        }
        return 86400000L;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final boolean sdkNeedRequestSettings() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("sdk_need_request_settings")) {
            return this.LIZJ.getBoolean("sdk_need_request_settings");
        }
        return false;
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final C453060Hiv LJJIJIIJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("widget_add_config")) {
            String string = this.LIZJ.getString("widget_add_config");
            C0HKN.LIZ(C453040Hit.class, this.LIZLLL).getClass();
            C453060Hiv c453060Hiv = (C453060Hiv) GsonUtils.LIZ(C453060Hiv.class, string);
            if (c453060Hiv == null) {
                return new C453060Hiv(CollectionsKt__CollectionsKt.emptyList(), WidgetAddAbilityType.UNKNOWN.getValue(), false, false, 5000L, 5000L, 500L);
            }
            return c453060Hiv;
        }
        C0HKN.LIZ(C453040Hit.class, this.LIZLLL).getClass();
        return new C453060Hiv(CollectionsKt__CollectionsKt.emptyList(), WidgetAddAbilityType.UNKNOWN.getValue(), false, false, 5000L, 5000L, 500L);
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final C453080Hix LJJJJLI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("oppo_seeding_card_config")) {
            String string = this.LIZJ.getString("oppo_seeding_card_config");
            C0HKN.LIZ(C453030His.class, this.LIZLLL).getClass();
            C453080Hix c453080Hix = (C453080Hix) GsonUtils.LIZ(C453080Hix.class, string);
            if (c453080Hix == null) {
                return new C453080Hix(13000000L, 14000000L, 33);
            }
            return c453080Hix;
        }
        C0HKN.LIZ(C453030His.class, this.LIZLLL).getClass();
        return new C453080Hix(13000000L, 14000000L, 33);
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final C1987507ji LJJJLL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("widget_event_config")) {
            String string = this.LIZJ.getString("widget_event_config");
            C0HKN.LIZ(C453050Hiu.class, this.LIZLLL).getClass();
            C1987507ji c1987507ji = (C1987507ji) GsonUtils.LIZ(C1987507ji.class, string);
            if (c1987507ji == null) {
                return new C1987507ji(CollectionsKt__CollectionsKt.emptyList(), 0);
            }
            return c1987507ji;
        }
        C0HKN.LIZ(C453050Hiu.class, this.LIZLLL).getClass();
        return new C1987507ji(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final C453070Hiw LJJLIIIJILLIZJL() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("auto_delete_expired_hw_search_data")) {
            String string = this.LIZJ.getString("auto_delete_expired_hw_search_data");
            C0HKN.LIZ(C453010Hiq.class, this.LIZLLL).getClass();
            C453070Hiw c453070Hiw = (C453070Hiw) GsonUtils.LIZ(C453070Hiw.class, string);
            if (c453070Hiw == null) {
                return new C453070Hiw(true, -1L, 0.0f, 100);
            }
            return c453070Hiw;
        }
        C0HKN.LIZ(C453010Hiq.class, this.LIZLLL).getClass();
        return new C453070Hiw(true, -1L, 0.0f, 100);
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final C463410Hzc LJZI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("enable_sys_suggestion_donation")) {
            String string = this.LIZJ.getString("enable_sys_suggestion_donation");
            C0HKN.LIZ(C453020Hir.class, this.LIZLLL).getClass();
            C463410Hzc c463410Hzc = (C463410Hzc) GsonUtils.LIZ(C463410Hzc.class, string);
            if (c463410Hzc == null) {
                return new C463410Hzc(false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), PageSessionHandleDelay.DEFAULT);
            }
            return c463410Hzc;
        }
        C0HKN.LIZ(C453020Hir.class, this.LIZLLL).getClass();
        return new C463410Hzc(false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.bytedance.user.engagement.common.settings.OnlineSettings
    public final JSONObject LLIIJI() {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null && c0hch.contains("icon_widget_ui_config")) {
            String string = this.LIZJ.getString("icon_widget_ui_config");
            C0HKN.LIZ(C453000Hip.class, this.LIZLLL).getClass();
            try {
                return new JSONObject(string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.set1.JsonObjectConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
                return new JSONObject();
            }
        }
        C0HKN.LIZ(C453000Hip.class, this.LIZLLL).getClass();
        return new JSONObject();
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Hin] */
    public OnlineSettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.LIZLLL = new C0HKJ() { // from class: X.0Hin
            @Override // X.C0HKJ
            public final <T> T create(Class<T> cls) {
                if (cls == C453020Hir.class) {
                    return (T) new Object() { // from class: X.0Hir
                    };
                }
                if (cls == C453000Hip.class) {
                    return (T) new Object() { // from class: X.0Hip
                    };
                }
                if (cls == C453010Hiq.class) {
                    return (T) new Object() { // from class: X.0Hiq
                    };
                }
                if (cls == C453040Hit.class) {
                    return (T) new Object() { // from class: X.0Hit
                    };
                }
                if (cls == C453050Hiu.class) {
                    return (T) new Object() { // from class: X.0Hiu
                    };
                }
                if (cls == C453030His.class) {
                    return (T) new Object() { // from class: X.0His
                    };
                }
                return null;
            }
        };
        this.LIZJ = c0hch;
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("enable_xiaoyi_donation")) {
                editorEdit.putBoolean("enable_xiaoyi_donation", C446860HXl.LIZIZ(jSONObject, "enable_xiaoyi_donation"));
            }
            if (jSONObject.has("enable_sys_suggestion_donation")) {
                editorEdit.putString("enable_sys_suggestion_donation", jSONObject.optString("enable_sys_suggestion_donation"));
            }
            if (jSONObject.has("default_hw_search_request_internal")) {
                editorEdit.putInt("default_hw_search_request_internal", jSONObject.optInt("default_hw_search_request_internal"));
            }
            if (jSONObject.has("default_xy_request_internal")) {
                editorEdit.putInt("default_xy_request_internal", jSONObject.optInt("default_xy_request_internal"));
            }
            if (jSONObject.has("hw_search_max_failed_cnt")) {
                editorEdit.putInt("hw_search_max_failed_cnt", jSONObject.optInt("hw_search_max_failed_cnt"));
            }
            if (jSONObject.has("hw_search_failure_rate_threshold")) {
                editorEdit.putFloat("hw_search_failure_rate_threshold", (float) jSONObject.optDouble("hw_search_failure_rate_threshold"));
            }
            if (jSONObject.has("enable_hw_search_donation")) {
                editorEdit.putBoolean("enable_hw_search_donation", C446860HXl.LIZIZ(jSONObject, "enable_hw_search_donation"));
            }
            if (jSONObject.has("icon_widget_ui_config")) {
                editorEdit.putString("icon_widget_ui_config", jSONObject.optString("icon_widget_ui_config"));
            }
            if (jSONObject.has("request_settings_interval")) {
                editorEdit.putLong("request_settings_interval", jSONObject.optLong("request_settings_interval"));
            }
            if (jSONObject.has("update_token_interval")) {
                editorEdit.putLong("update_token_interval", jSONObject.optLong("update_token_interval"));
            }
            if (jSONObject.has("enable_icon_widget")) {
                editorEdit.putBoolean("enable_icon_widget", C446860HXl.LIZIZ(jSONObject, "enable_icon_widget"));
            }
            if (jSONObject.has("auto_delete_expired_hw_search_data")) {
                editorEdit.putString("auto_delete_expired_hw_search_data", jSONObject.optString("auto_delete_expired_hw_search_data"));
            }
            if (jSONObject.has("sdk_need_request_settings")) {
                editorEdit.putBoolean("sdk_need_request_settings", C446860HXl.LIZIZ(jSONObject, "sdk_need_request_settings"));
            }
            if (jSONObject.has("widget_add_config")) {
                editorEdit.putString("widget_add_config", jSONObject.optString("widget_add_config"));
            }
            if (jSONObject.has("widget_event_config")) {
                editorEdit.putString("widget_event_config", jSONObject.optString("widget_event_config"));
            }
            if (jSONObject.has("widget_status_report_interval")) {
                editorEdit.putLong("widget_status_report_interval", jSONObject.optLong("widget_status_report_interval"));
            }
            if (jSONObject.has("oppo_seeding_card_config")) {
                editorEdit.putString("oppo_seeding_card_config", jSONObject.optString("oppo_seeding_card_config"));
            }
            if (jSONObject.has("refactor_build_remote_view_method")) {
                editorEdit.putString("refactor_build_remote_view_method", jSONObject.optString("refactor_build_remote_view_method"));
            }
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
