package com.ss.android.ugc.aweme.face2face.group.model;

import X.C1376630loo;
import X.C1376710low;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.face2face.bean.GroupTaskInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EnterF2fParams implements Serializable {
    public static final C1376630loo Companion = new Object() { // from class: X.0loo
    };
    public static C1376710low enterF2fCallback;
    public transient C1376710low a;
    public HashMap<String, String> extMobParams;
    public HashMap<String, String> extParams;
    public GroupTaskInfo groupTaskInfo;
    public HlgParamsFor2023 hlgParamsFor2023;
    public String inputCommand;
    public String leaveMethod;
    public PitayaTaskInfo mango2025TaskInfo;
    public String ticket;
    public boolean wasThereFriends;
    public String enterMethodLog = "";
    public String enterFromLog = "";
    public int enterType = -1;
    public String enterFrom = "douyidou";
    public String groupId = "";
    public int inputCommandNo = 1;

    public static final class HlgParamsFor2023 implements Serializable {
        public String bgUrl;
        public boolean fromLibra;
        public int groupCountLimitFor2023SpringFestival;
        public boolean numberUiForHLG;
        public String smallBgUrl;
        public String subTitle;
        public String taskId;
        public String title;
        public boolean wordUiForHLG;
        public List<String> workList;

        public final String getBgUrl() {
            return this.bgUrl;
        }

        public final boolean getFromLibra() {
            return this.fromLibra;
        }

        public final int getGroupCountLimitFor2023SpringFestival() {
            return this.groupCountLimitFor2023SpringFestival;
        }

        public final boolean getNumberUiForHLG() {
            return this.numberUiForHLG;
        }

        public final String getSmallBgUrl() {
            return this.smallBgUrl;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getWordUiForHLG() {
            return this.wordUiForHLG;
        }

        public final List<String> getWorkList() {
            return this.workList;
        }

        public final void setBgUrl(String str) {
            this.bgUrl = str;
        }

        public final void setFromLibra(boolean z) {
            this.fromLibra = z;
        }

        public final void setGroupCountLimitFor2023SpringFestival(int i) {
            this.groupCountLimitFor2023SpringFestival = i;
        }

        public final void setNumberUiForHLG(boolean z) {
            this.numberUiForHLG = z;
        }

        public final void setSmallBgUrl(String str) {
            this.smallBgUrl = str;
        }

        public final void setSubTitle(String str) {
            this.subTitle = str;
        }

        public final void setTaskId(String str) {
            this.taskId = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final void setWordUiForHLG(boolean z) {
            this.wordUiForHLG = z;
        }

        public final void setWorkList(List<String> list) {
            this.workList = list;
        }
    }

    public final C1376710low getCallback() {
        return this.a;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromLog() {
        return this.enterFromLog;
    }

    public final String getEnterMethodLog() {
        return this.enterMethodLog;
    }

    public final int getEnterType() {
        return this.enterType;
    }

    public final HashMap<String, String> getExtMobParams() {
        return this.extMobParams;
    }

    public final HashMap<String, String> getExtParams() {
        return this.extParams;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final GroupTaskInfo getGroupTaskInfo() {
        return this.groupTaskInfo;
    }

    public final HlgParamsFor2023 getHlgParamsFor2023() {
        return this.hlgParamsFor2023;
    }

    public final int getInputCommandNo() {
        return this.inputCommandNo;
    }

    public final String getLeaveMethod() {
        return this.leaveMethod;
    }

    public final PitayaTaskInfo getMango2025TaskInfo() {
        return this.mango2025TaskInfo;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final boolean getWasThereFriends() {
        return this.wasThereFriends;
    }

    public final String getInputCommand() {
        String str = this.inputCommand;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getTaskId() {
        HlgParamsFor2023 hlgParamsFor2023 = this.hlgParamsFor2023;
        if (hlgParamsFor2023 != null) {
            return hlgParamsFor2023.getTaskId();
        }
        return null;
    }

    public final int groupCountLimitFor2023SpringFestival() {
        HlgParamsFor2023 hlgParamsFor2023;
        if (!isUiForHLG() || (hlgParamsFor2023 = this.hlgParamsFor2023) == null) {
            return 0;
        }
        return hlgParamsFor2023.getGroupCountLimitFor2023SpringFestival();
    }

    public final boolean isFromLibraForDefault() {
        HlgParamsFor2023 hlgParamsFor2023 = this.hlgParamsFor2023;
        if (hlgParamsFor2023 == null || !hlgParamsFor2023.getFromLibra()) {
            return false;
        }
        return true;
    }

    public final boolean isNumberUiForHLG() {
        HlgParamsFor2023 hlgParamsFor2023 = this.hlgParamsFor2023;
        if (hlgParamsFor2023 == null || !hlgParamsFor2023.getNumberUiForHLG()) {
            return false;
        }
        return true;
    }

    public final boolean isUiForHLG() {
        if (!isNumberUiForHLG() && !isWordUiForHLG()) {
            return false;
        }
        return true;
    }

    public final boolean isWordUiForHLG() {
        HlgParamsFor2023 hlgParamsFor2023 = this.hlgParamsFor2023;
        if (hlgParamsFor2023 == null || !hlgParamsFor2023.getWordUiForHLG()) {
            return false;
        }
        return true;
    }

    public final String getPasswordTypeForLog() {
        if (isNumberUiForHLG() || !isWordUiForHLG()) {
            return "number";
        }
        return "text";
    }

    public final String getEnterSourceForServer() {
        if (this.hlgParamsFor2023 == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this.enterFromLog);
        sb.append('-');
        sb.append(this.enterMethodLog);
        String strRelease = StringBuilderCache.release(sb);
        if (isNumberUiForHLG()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("-num");
            return StringBuilderCache.release(sb2);
        }
        if (!isWordUiForHLG()) {
            return strRelease;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("-text");
        return StringBuilderCache.release(sb3);
    }

    public final void setCallback(C1376710low c1376710low) {
        this.a = c1376710low;
    }

    public final void setEnterType(int i) {
        this.enterType = i;
    }

    public final void setExtMobParams(HashMap<String, String> map) {
        this.extMobParams = map;
    }

    public final void setExtParams(HashMap<String, String> map) {
        this.extParams = map;
    }

    public final void setGroupTaskInfo(GroupTaskInfo groupTaskInfo) {
        this.groupTaskInfo = groupTaskInfo;
    }

    public final void setHlgParamsFor2023(HlgParamsFor2023 hlgParamsFor2023) {
        this.hlgParamsFor2023 = hlgParamsFor2023;
    }

    public final void setInputCommandNo(int i) {
        this.inputCommandNo = i;
    }

    public final void setLeaveMethod(String str) {
        this.leaveMethod = str;
    }

    public final void setMango2025TaskInfo(PitayaTaskInfo pitayaTaskInfo) {
        this.mango2025TaskInfo = pitayaTaskInfo;
    }

    public final void setTicket(String str) {
        this.ticket = str;
    }

    public final void setWasThereFriends(boolean z) {
        this.wasThereFriends = z;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterFromLog(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFromLog = str;
    }

    public final void setEnterMethodLog(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethodLog = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setInputCommand(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.inputCommand = command;
    }

    public final void addParamsToExtMobParams(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> map = this.extMobParams;
        if (map != null) {
            params.putAll(map);
        }
        this.extMobParams = params;
    }

    public final void addMob(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.extMobParams == null) {
            this.extMobParams = new HashMap<>();
        }
        HashMap<String, String> map = this.extMobParams;
        if (map != null) {
            map.put(key, value);
        }
    }

    public final void tryAddMob(String key, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        LIZ(key, new ALambdaS941S0100000_4(eventMapBuilder, 38));
    }

    public final void tryAddMob(String key, final HashMap<String, String> eventMapBuilder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        LIZ(key, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams.tryAddMob.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                String key2 = str;
                Intrinsics.checkNotNullParameter(key2, "key");
                eventMapBuilder.put(key2, str2);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZ(String str, Function2<? super String, ? super String, Unit> function2) {
        String taskId = getTaskId();
        String str2 = null;
        switch (str.hashCode()) {
            case -2099387584:
                if (str.equals("chat_game_type")) {
                    if (taskId != null && taskId.length() > 0) {
                        function2.invoke(str, "create_face_to_face_group");
                        break;
                    } else {
                        HashMap<String, String> map = this.extMobParams;
                        if (map != null && map.containsKey(str)) {
                            HashMap<String, String> map2 = this.extMobParams;
                            if (map2 != null) {
                                str2 = map2.get(str);
                            }
                            function2.invoke(str, str2);
                            break;
                        }
                    }
                }
                break;
            case -1537240555:
                if (str.equals("task_id") && taskId != null && taskId.length() > 0) {
                    function2.invoke(str, taskId);
                    break;
                }
                break;
            case 180927924:
                if (str.equals("task_type")) {
                    if (taskId != null && taskId.length() > 0) {
                        function2.invoke(str, "99");
                        break;
                    } else {
                        HashMap<String, String> map3 = this.extMobParams;
                        if (map3 != null && map3.containsKey(str)) {
                            HashMap<String, String> map4 = this.extMobParams;
                            if (map4 != null) {
                                str2 = map4.get(str);
                            }
                            function2.invoke(str, str2);
                            break;
                        }
                    }
                }
                break;
            case 409663070:
                if (str.equals("password_type")) {
                    function2.invoke(str, getPasswordTypeForLog());
                    break;
                }
                break;
            case 466174412:
                if (str.equals("pitaya_create_group_type")) {
                    if (taskId != null && taskId.length() > 0) {
                        if (isNumberUiForHLG()) {
                            function2.invoke(str, "face_to_face");
                            break;
                        } else if (isWordUiForHLG()) {
                            function2.invoke(str, "face_to_face_text");
                            break;
                        }
                    } else {
                        HashMap<String, String> map5 = this.extMobParams;
                        if (map5 != null && map5.containsKey(str)) {
                            HashMap<String, String> map6 = this.extMobParams;
                            if (map6 != null) {
                                str2 = map6.get(str);
                            }
                            function2.invoke(str, str2);
                            break;
                        }
                    }
                }
                break;
            case 549422046:
                if (str.equals("params_for_activity")) {
                    if (isUiForHLG() && !isFromLibraForDefault()) {
                        function2.invoke(str, "ug_activity");
                        break;
                    } else {
                        HashMap<String, String> map7 = this.extMobParams;
                        if (map7 != null && map7.containsKey(str)) {
                            HashMap<String, String> map8 = this.extMobParams;
                            if (map8 != null) {
                                str2 = map8.get(str);
                            }
                            function2.invoke(str, str2);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
