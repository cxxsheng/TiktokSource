package com.ss.android.ugc.aweme.closefriends.anim;

import X.C2381141I2z;
import X.InterfaceC2381091I2u;
import X.InterfaceC2381131I2y;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes49.dex */
public interface IMomentPageShareAnimService {
    void LIZ(C2381141I2z c2381141I2z);

    void LIZIZ(C2381141I2z c2381141I2z);

    void LIZJ();

    Bundle LIZLLL(FragmentActivity fragmentActivity, View view, View view2, boolean z, int i);

    void LJ(InterfaceC2381131I2y interfaceC2381131I2y);

    void LJFF();

    void LJI();

    void LJII(InterfaceC2381091I2u interfaceC2381091I2u);

    boolean LJIIJJI();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes24.dex */
    public static final class TransitionScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TransitionScene[] $VALUES;
        public static final TransitionScene FAMILIAR_SKYLINE;
        public static final TransitionScene IM_SESSION_AND_CHAT;
        public static final TransitionScene IM_SKYLINE;
        public static final TransitionScene NOTIFICATION;

        public static EnumEntries<TransitionScene> getEntries() {
            return $ENTRIES;
        }

        public static TransitionScene[] values() {
            return (TransitionScene[]) $VALUES.clone();
        }

        static {
            TransitionScene transitionScene = new TransitionScene("FAMILIAR_SKYLINE", 0);
            FAMILIAR_SKYLINE = transitionScene;
            TransitionScene transitionScene2 = new TransitionScene("IM_SKYLINE", 1);
            IM_SKYLINE = transitionScene2;
            TransitionScene transitionScene3 = new TransitionScene("NOTIFICATION", 2);
            NOTIFICATION = transitionScene3;
            TransitionScene transitionScene4 = new TransitionScene("IM_SESSION_AND_CHAT", 3);
            IM_SESSION_AND_CHAT = transitionScene4;
            TransitionScene[] transitionSceneArr = {transitionScene, transitionScene2, transitionScene3, transitionScene4};
            $VALUES = transitionSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(transitionSceneArr);
        }

        public static TransitionScene valueOf(String str) {
            return (TransitionScene) Enum.valueOf(TransitionScene.class, str);
        }

        public TransitionScene(String str, int i) {
        }
    }
}
