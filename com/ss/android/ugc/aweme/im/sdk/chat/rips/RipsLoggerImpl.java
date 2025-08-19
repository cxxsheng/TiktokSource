package com.ss.android.ugc.aweme.im.sdk.chat.rips;

import X.C1866710yZG;
import X.InterfaceC1737870vDS;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class RipsLoggerImpl implements InterfaceC1737870vDS {
    public static Scene LJI;
    public final Function0<Map<String, String>> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene ChatRoom;
        public static final Scene SessionList;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("SessionList", 0);
            SessionList = scene;
            Scene scene2 = new Scene("ChatRoom", 1);
            ChatRoom = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RipsLoggerImpl(Function0<? extends Map<String, String>> holderDataProvider) {
        Intrinsics.checkNotNullParameter(holderDataProvider, "holderDataProvider");
        this.LIZIZ = holderDataProvider;
        this.LIZJ = "rips_vm_time_chat_room";
        this.LIZLLL = "rips_task_time_chat_room";
        this.LJ = "rips_vm_time_session_list";
        this.LJFF = "rips_task_time_session_list";
    }

    @Override // X.InterfaceC1737870vDS
    public final void log(String tag, String info) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        IMLog.i(tag, info);
    }

    @Override // X.InterfaceC1737870vDS
    public final void LIZ(Map<String, String> vmData, Map<String, String> taskData) {
        Intrinsics.checkNotNullParameter(vmData, "vmData");
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        if (!vmData.isEmpty()) {
            if (LJI == Scene.SessionList) {
                C1866710yZG.LJFF(this.LJ, vmData);
                ApmAgent.monitorEvent(this.LJFF, null, new JSONObject(MapsKt__MapsKt.plus(taskData, this.LIZIZ.invoke())), null);
            } else {
                if (LJI != Scene.ChatRoom) {
                    return;
                }
                C1866710yZG.LJFF(this.LIZJ, vmData);
                ApmAgent.monitorEvent(this.LIZLLL, null, new JSONObject(MapsKt__MapsKt.plus(taskData, this.LIZIZ.invoke())), null);
            }
        }
    }
}
