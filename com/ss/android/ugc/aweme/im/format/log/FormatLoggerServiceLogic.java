package com.ss.android.ugc.aweme.im.format.log;

import X.C0IUU;
import X.C1706770uPI;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C1731290v2q;
import X.C2008907nA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1708010uRI;
import X.InterfaceC1728110uxi;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class FormatLoggerServiceLogic extends RipsServiceLogic implements InterfaceC1708010uRI {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ReadOnlyProperty c;
    public final SessionInfo d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10594m;
    public String n;
    public String o;
    public String p;
    public int q;
    public Message r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, String> f10595t;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final FormatPlayServiceLogic LJIIZILJ() {
        return (FormatPlayServiceLogic) this.c.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLoggerServiceLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1708010uRI
    public final void LIZ() {
        Object obj;
        String value;
        String value2;
        String value3;
        String value4;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl12;
        String strLJIIIZ;
        C1711350uWg c1711350uWg3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtPl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoOl1;
        HashMap map = new HashMap();
        if (this.e > 0) {
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.e));
            this.e = 0L;
            if (!this.g) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("have_chat", obj);
            map.put("is_disconnect", "0");
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ = LJIIZILJ();
            String str = "";
            if (formatPlayServiceLogicLJIIZILJ == null || (c1711350uWg5 = formatPlayServiceLogicLJIIZILJ.e) == null || (interfaceC1702306eoOl1 = c1711350uWg5.ol1()) == null || (value = interfaceC1702306eoOl1.getValue()) == null) {
                value = "";
            }
            map.put("search_id", value);
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ2 = LJIIZILJ();
            if (formatPlayServiceLogicLJIIZILJ2 == null || (c1711350uWg4 = formatPlayServiceLogicLJIIZILJ2.e) == null || (interfaceC1162204ZtMl1 = c1711350uWg4.ml1()) == null || (value2 = interfaceC1162204ZtMl1.getValue()) == null) {
                value2 = "";
            }
            map.put("search_keyword", value2);
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ3 = LJIIZILJ();
            if (formatPlayServiceLogicLJIIZILJ3 == null || (c1711350uWg3 = formatPlayServiceLogicLJIIZILJ3.e) == null || (interfaceC1162204ZtPl1 = c1711350uWg3.pl1()) == null || (value3 = interfaceC1162204ZtPl1.getValue()) == null) {
                value3 = "";
            }
            map.put("search_result_id", value3);
            map.put("message_index", String.valueOf(this.q));
            map.put("last_click_sug_id", this.l);
            map.put("last_click_req_id", this.f10594m);
            this.i = "";
            this.j = "";
            this.k = "";
            this.l = "";
            this.f10594m = "";
            this.n = "";
            this.o = "";
            this.p = "";
            if (this.g) {
                if (this.s > 0) {
                    map.put("last_req_id_interval", String.valueOf(System.currentTimeMillis() - this.s));
                }
                Message message = this.r;
                if (message != null && (strLJIIIZ = C1709400uTX.LJIIIZ(message)) != null) {
                    str = strLJIIIZ;
                }
                map.put("last_req_id", str);
            }
            try {
                FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ4 = LJIIZILJ();
                String value5 = null;
                if (formatPlayServiceLogicLJIIZILJ4 != null && (c1711350uWg2 = formatPlayServiceLogicLJIIZILJ4.e) != null && (interfaceC1162204ZtLl12 = c1711350uWg2.ll1()) != null) {
                    value4 = interfaceC1162204ZtLl12.getValue();
                } else {
                    value4 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(value4)) {
                    FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ5 = LJIIZILJ();
                    if (formatPlayServiceLogicLJIIZILJ5 != null && (c1711350uWg = formatPlayServiceLogicLJIIZILJ5.e) != null && (interfaceC1162204ZtLl1 = c1711350uWg.ll1()) != null) {
                        value5 = interfaceC1162204ZtLl1.getValue();
                    }
                    JSONObject jSONObject = new JSONObject(value5);
                    map.put("format_card_req_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_req_id"));
                    map.put("format_card_message_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_message_id"));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.log.for13", "lexifor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJIJ("format_exit_space", map);
        }
    }

    public final Bundle LJIILLIIL() {
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        String value;
        String value2;
        Long value3;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        Long value4;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        String value5;
        Long lValueOf;
        C1711350uWg c1711350uWg3;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value6;
        String str;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value7;
        FormatRoom.FormatUser formatInfo;
        FormatRoom value8;
        Owner owner;
        C1711350uWg c1711350uWg6;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg7;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        C1711350uWg c1711350uWg8;
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ = LJIIZILJ();
        String strLJIIIZ = null;
        if (formatPlayServiceLogicLJIIZILJ != null && (c1711350uWg8 = formatPlayServiceLogicLJIIZILJ.e) != null) {
            interfaceC1162704ZyKl1 = c1711350uWg8.kl1();
        } else {
            interfaceC1162704ZyKl1 = null;
        }
        Bundle bundle = new Bundle();
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ2 = LJIIZILJ();
        String str2 = "";
        if (formatPlayServiceLogicLJIIZILJ2 == null || (c1711350uWg7 = formatPlayServiceLogicLJIIZILJ2.e) == null || (interfaceC1702306eoFl1 = c1711350uWg7.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
            value = "";
        }
        bundle.putString("format_enter_from", value);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ3 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ3 == null || (c1711350uWg6 = formatPlayServiceLogicLJIIZILJ3.e) == null || (interfaceC1702306eoGl1 = c1711350uWg6.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
            value2 = "";
        }
        bundle.putString("format_enter_method", value2);
        if (interfaceC1162704ZyKl1 != null && (value8 = interfaceC1162704ZyKl1.getValue()) != null && (owner = value8.getOwner()) != null) {
            value3 = Long.valueOf(owner.getUserId());
        } else {
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ4 = LJIIZILJ();
            if (formatPlayServiceLogicLJIIZILJ4 != null && (c1711350uWg = formatPlayServiceLogicLJIIZILJ4.e) != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
                value3 = interfaceC1702306eoJl1.getValue();
            } else {
                value3 = null;
            }
        }
        bundle.putString("format_owner_id", String.valueOf(value3));
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ5 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ5 != null && (c1711350uWg5 = formatPlayServiceLogicLJIIZILJ5.e) != null && (interfaceC1162704ZyKl12 = c1711350uWg5.kl1()) != null && (value7 = interfaceC1162704ZyKl12.getValue()) != null && (formatInfo = value7.getFormatInfo()) != null) {
            value4 = Long.valueOf(formatInfo.getFormatId());
        } else {
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ6 = LJIIZILJ();
            if (formatPlayServiceLogicLJIIZILJ6 != null && (c1711350uWg2 = formatPlayServiceLogicLJIIZILJ6.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg2.il1()) != null) {
                value4 = interfaceC1162204ZtIl1.getValue();
            } else {
                value4 = null;
            }
        }
        bundle.putString("format_id", String.valueOf(value4));
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ7 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ7 == null || (c1711350uWg4 = formatPlayServiceLogicLJIIZILJ7.e) == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value5 = interfaceC1702306eoAl1.getValue()) == null) {
            value5 = "0";
        }
        bundle.putString("format_digital_human_id", value5);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ8 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ8 != null && (c1711350uWg3 = formatPlayServiceLogicLJIIZILJ8.e) != null && (interfaceC1162704ZyDl1 = c1711350uWg3.dl1()) != null && (value6 = interfaceC1162704ZyDl1.getValue()) != null && (str = value6.get("session_id")) != null) {
            str2 = str;
        }
        bundle.putString("chat_id", str2);
        bundle.putString("message_index", String.valueOf(this.q));
        bundle.putString("req_index", String.valueOf(this.h));
        Message message = this.r;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        bundle.putString("last_message_id", String.valueOf(lValueOf));
        Message message2 = this.r;
        if (message2 != null) {
            strLJIIIZ = C1709400uTX.LJIIIZ(message2);
        }
        bundle.putString("last_req_id", String.valueOf(strLJIIIZ));
        bundle.putString("last_click_sug_id", this.l);
        bundle.putString("last_click_req_id", this.f10594m);
        bundle.putString("is_format", ProfileManager.VERSION);
        return bundle;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1706770uPI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJI(event.LIZIZ, event.LIZ, event.LIZJ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0IUU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJ(event.LIZ, event.LIZIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2008907nA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f && event.LIZ > 0) {
            this.f = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf(event.LIZ));
            LJIJ(FormatMonitorData.OpenFormatDuration.getEventName(), linkedHashMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLoggerServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f10594m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.f10595t = new LinkedHashMap();
    }

    @Override // X.InterfaceC1708010uRI
    public final void LJII(FormatRoom room) {
        String value;
        String value2;
        String value3;
        Object value4;
        String value5;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl12;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoHl1;
        String value6;
        C1711350uWg c1711350uWg4;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1711350uWg c1711350uWg5;
        InterfaceC1162204Zt<String> interfaceC1162204ZtPl1;
        C1711350uWg c1711350uWg6;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        C1711350uWg c1711350uWg7;
        InterfaceC1702306eo<String> interfaceC1702306eoOl1;
        Intrinsics.checkNotNullParameter(room, "room");
        this.e = System.currentTimeMillis();
        HashMap map = new HashMap();
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ = LJIIZILJ();
        String str = "";
        if (formatPlayServiceLogicLJIIZILJ == null || (c1711350uWg7 = formatPlayServiceLogicLJIIZILJ.e) == null || (interfaceC1702306eoOl1 = c1711350uWg7.ol1()) == null || (value = interfaceC1702306eoOl1.getValue()) == null) {
            value = "";
        }
        map.put("search_id", value);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ2 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ2 == null || (c1711350uWg6 = formatPlayServiceLogicLJIIZILJ2.e) == null || (interfaceC1162204ZtMl1 = c1711350uWg6.ml1()) == null || (value2 = interfaceC1162204ZtMl1.getValue()) == null) {
            value2 = "";
        }
        map.put("search_keyword", value2);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ3 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ3 == null || (c1711350uWg5 = formatPlayServiceLogicLJIIZILJ3.e) == null || (interfaceC1162204ZtPl1 = c1711350uWg5.pl1()) == null || (value3 = interfaceC1162204ZtPl1.getValue()) == null) {
            value3 = "";
        }
        map.put("search_result_id", value3);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ4 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ4 == null || (c1711350uWg4 = formatPlayServiceLogicLJIIZILJ4.e) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg4.u.LIZ(c1711350uWg4, C1711350uWg.F[19])) == null || (value4 = interfaceC1162304Zu.getValue()) == null) {
            value4 = "";
        }
        map.put("item_from", value4);
        FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ5 = LJIIZILJ();
        if (formatPlayServiceLogicLJIIZILJ5 != null && (c1711350uWg3 = formatPlayServiceLogicLJIIZILJ5.e) != null && (interfaceC1702306eoHl1 = c1711350uWg3.hl1()) != null && (value6 = interfaceC1702306eoHl1.getValue()) != null) {
            str = value6;
        }
        map.put("group_id", str);
        try {
            FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ6 = LJIIZILJ();
            String value7 = null;
            if (formatPlayServiceLogicLJIIZILJ6 != null && (c1711350uWg2 = formatPlayServiceLogicLJIIZILJ6.e) != null && (interfaceC1162204ZtLl12 = c1711350uWg2.ll1()) != null) {
                value5 = interfaceC1162204ZtLl12.getValue();
            } else {
                value5 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(value5)) {
                FormatPlayServiceLogic formatPlayServiceLogicLJIIZILJ7 = LJIIZILJ();
                if (formatPlayServiceLogicLJIIZILJ7 != null && (c1711350uWg = formatPlayServiceLogicLJIIZILJ7.e) != null && (interfaceC1162204ZtLl1 = c1711350uWg.ll1()) != null) {
                    value7 = interfaceC1162204ZtLl1.getValue();
                }
                JSONObject jSONObject = new JSONObject(value7);
                map.put("format_card_req_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_req_id"));
                map.put("format_card_message_id", JSONObjectProtectorUtils.getString(jSONObject, "format_card_message_id"));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.log.for13", "lenfor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJIJ("format_enter_space", map);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:0|2|(1:4)|5|(34:7|(0)(1:11)|12|(1:18)|19|(1:25)|26|(2:(1:35)|36)|37|165|40|(1:46)|47|(4:50|(1:172)(3:169|54|173)|170|48)|167|(1:(1:164)(1:163))(1:60)|61|(1:(1:159))(1:65)|66|(1:68)|(1:74)|75|(10:77|(1:83)|84|(1:92)|93|(1:99)|100|(1:106)|107|(1:115))|(1:121)|122|(1:130)|131|(1:145)|146|(1:148)|149|(1:153)|154|155)(1:38)|39|12|(2:14|18)(0)|19|(2:21|25)(0)|26|(2:28|(3:31|35|36)(0))(0)|37|165|40|(3:42|44|46)|47|(1:48)|167|(2:58|(2:161|164)(0))(0)|61|(2:63|(2:157|159))(0)|66|(0)|(2:70|74)(0)|75|(0)|(3:117|119|121)|122|(2:124|130)(0)|131|(2:133|145)(0)|146|(0)|149|(2:151|153)|154|155) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bc, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bd, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.s.a.u.aw.i.for.log.for13", "pucomlp", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.im.service.utils.IMLog.e("FormatLogger", "parse schema log_extra error");
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2 A[Catch: JSONException -> 0x00bc, TryCatch #0 {JSONException -> 0x00bc, blocks: (B:40:0x0082, B:42:0x0086, B:44:0x008c, B:47:0x0095, B:48:0x009c, B:50:0x00a2, B:52:0x00b2, B:54:0x00b8), top: B:165:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.String r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic.LJIJ(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJI(Message message, String eventName, Map map) {
        String str;
        int length;
        TextContent textContent;
        String text;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(message, "message");
        if (map == null) {
            map = new LinkedHashMap();
        }
        map.put("req_id", C1709400uTX.LJIIIZ(message));
        map.put("message_id", String.valueOf(message.getMsgId()));
        String str2 = "";
        map.put("message_index", "");
        if (message.isSelf()) {
            str = "user";
        } else {
            str = "format_digital_human";
        }
        map.put("message_from", str);
        map.put("message_method", C1709400uTX.LJII(message));
        map.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
        map.put("im_msgtype", String.valueOf(message.getMsgType()));
        map.put("im_awetype", String.valueOf(C1731290v2q.LIZJ(message)));
        Object contentObj = message.getContentObj();
        if ((contentObj instanceof TextContent) && (textContent = (TextContent) contentObj) != null && (text = textContent.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        map.put("message_length", String.valueOf(length));
        String str3 = message.getLocalExt().get("format_sug_id");
        if (str3 != null) {
            str2 = str3;
        }
        map.put("sug_id", str2);
        map.put("last_click_sug_id", this.l);
        map.put("last_click_req_id", this.f10594m);
        String strLIZLLL = MessageExtKt.LIZLLL(message);
        if (strLIZLLL != null) {
            map.put("emoji_type", strLIZLLL);
        }
        LJIJ(eventName, map);
    }
}
