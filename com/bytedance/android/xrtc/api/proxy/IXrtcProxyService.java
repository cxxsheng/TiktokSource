package com.bytedance.android.xrtc.api.proxy;

import X.C1302430jt8;
import X.C1751720vZn;
import X.C1827130xXQ;
import X.C1837710xoU;
import X.C1837750xoY;
import X.InterfaceC1837770xoa;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXrtcProxyService {
    boolean LIZ();

    boolean LIZIZ();

    boolean LIZJ(Activity activity);

    boolean LIZLLL();

    String LJ();

    void LJFF(Activity activity, Uri uri);

    void LJI(Context context, Uri uri, boolean z);

    boolean LJII();

    boolean LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ(HashMap<String, String> map, Function1<Object, Unit> function1);

    boolean LJIIJJI();

    boolean LJIIL();

    void LJIILIIL();

    boolean LJIILJJIL(String str);

    void LJIILL(C1751720vZn c1751720vZn);

    void LJIILLIIL(String str, Long l, boolean z);

    void LJIIZILJ();

    void LJIJ(List list);

    List<Pair<String, IJavaMethod>> LJIJI(WeakReference<Context> weakReference, IESJsBridge iESJsBridge);

    void LJIJJ();

    void LJIJJLI(Long l, List<Pair<Long, String>> list, String str, String str2, String str3, String str4, String str5, String str6, C1837750xoY c1837750xoY, C1827130xXQ c1827130xXQ, int i, String str7, Integer num, boolean z, boolean z2, Function1<? super Boolean, Unit> function1);

    void LJIL();

    void LJJ(InterfaceC1837770xoa interfaceC1837770xoa);

    void LJJI(Aweme aweme, boolean z);

    void LJJIFFI(Function0 function0, Function0 function02);

    boolean LJJII(int i);

    void LJJIII(long j, String str, String str2, String str3, XrMobParams xrMobParams);

    C1837710xoU LJJIIJ();

    boolean LJJIIJZLJL();

    void LJJIIZ();

    C1302430jt8 LJJIIZI();

    boolean isInAvCall();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes24.dex */
    public static final class GameCallType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameCallType[] $VALUES;
        public static final GameCallType INVITE_GROUP;
        public static final GameCallType INVITE_ONE;
        public static final GameCallType WITHOUT_INVITE;
        public final int value;

        public static EnumEntries<GameCallType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GameCallType[] values() {
            return (GameCallType[]) $VALUES.clone();
        }

        static {
            GameCallType gameCallType = new GameCallType("WITHOUT_INVITE", 0, 0);
            WITHOUT_INVITE = gameCallType;
            GameCallType gameCallType2 = new GameCallType("INVITE_ONE", 1, 1);
            INVITE_ONE = gameCallType2;
            GameCallType gameCallType3 = new GameCallType("INVITE_GROUP", 2, 2);
            INVITE_GROUP = gameCallType3;
            GameCallType[] gameCallTypeArr = {gameCallType, gameCallType2, gameCallType3};
            $VALUES = gameCallTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameCallTypeArr);
        }

        public static GameCallType valueOf(String str) {
            return (GameCallType) Enum.valueOf(GameCallType.class, str);
        }

        public GameCallType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes29.dex */
    public static final class TaskType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskType[] $VALUES;
        public static final TaskType LIVESHOW;
        public static final TaskType QIXI;
        public static final TaskType SUMMER;
        public final int value;

        public static EnumEntries<TaskType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TaskType[] values() {
            return (TaskType[]) $VALUES.clone();
        }

        static {
            TaskType taskType = new TaskType("SUMMER", 0, 0);
            SUMMER = taskType;
            TaskType taskType2 = new TaskType("QIXI", 1, 100);
            QIXI = taskType2;
            TaskType taskType3 = new TaskType("LIVESHOW", 2, 101);
            LIVESHOW = taskType3;
            TaskType[] taskTypeArr = {taskType, taskType2, taskType3};
            $VALUES = taskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskTypeArr);
        }

        public static TaskType valueOf(String str) {
            return (TaskType) Enum.valueOf(TaskType.class, str);
        }

        public TaskType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
