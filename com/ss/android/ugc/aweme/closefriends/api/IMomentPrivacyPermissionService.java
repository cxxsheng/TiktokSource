package com.ss.android.ugc.aweme.closefriends.api;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes30.dex */
public interface IMomentPrivacyPermissionService {
    boolean LIZ(Activity activity, String str);

    boolean LIZIZ(Context context);

    int LIZJ();

    boolean LIZLLL(Context context, String... strArr);

    void LJ();

    void LJFF();

    boolean LJI(Context context, String str);

    void LJII(FragmentActivity fragmentActivity, Function0<Unit> function0, Function0<Unit> function02);

    void LJIIIIZZ(FragmentActivity fragmentActivity, String[] strArr, MomentPermissionScene momentPermissionScene, Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> function3);

    void LJIIIZ();

    boolean LJIIJ(Context context);

    void LJIIJJI();

    void LJIIL(FragmentActivity fragmentActivity, String str, Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> function3);

    void LJIILIIL();

    boolean LJIILJJIL(Context context);

    void LJIILL(Context context, Function0<Unit> function0, Function0<Unit> function02);

    void LJIILLIIL();

    boolean LJIIZILJ(FragmentActivity fragmentActivity);

    String LJIJ();

    void LJIJI(FragmentActivity fragmentActivity, String str, MomentPermissionScene momentPermissionScene, Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> function3);

    boolean LJIJJ(Context context);

    String getVisiblePermissionDesc(int i, boolean z, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MomentPermissionScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MomentPermissionScene[] $VALUES;
        public static final MomentPermissionScene API_34_STORAGE_IMAGE;
        public static final MomentPermissionScene SET_MOMENT_SAVE_LOCAL_BY_AUTO;

        public static EnumEntries<MomentPermissionScene> getEntries() {
            return $ENTRIES;
        }

        public static MomentPermissionScene[] values() {
            return (MomentPermissionScene[]) $VALUES.clone();
        }

        static {
            MomentPermissionScene momentPermissionScene = new MomentPermissionScene("SET_MOMENT_SAVE_LOCAL_BY_AUTO", 0);
            SET_MOMENT_SAVE_LOCAL_BY_AUTO = momentPermissionScene;
            MomentPermissionScene momentPermissionScene2 = new MomentPermissionScene("API_34_STORAGE_IMAGE", 1);
            API_34_STORAGE_IMAGE = momentPermissionScene2;
            MomentPermissionScene[] momentPermissionSceneArr = {momentPermissionScene, momentPermissionScene2};
            $VALUES = momentPermissionSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(momentPermissionSceneArr);
        }

        public static MomentPermissionScene valueOf(String str) {
            return (MomentPermissionScene) Enum.valueOf(MomentPermissionScene.class, str);
        }

        public MomentPermissionScene(String str, int i) {
        }
    }
}
