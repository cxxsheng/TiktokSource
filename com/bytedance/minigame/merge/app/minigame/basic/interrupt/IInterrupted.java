package com.bytedance.minigame.merge.app.minigame.basic.interrupt;

/* loaded from: classes4.dex */
public interface IInterrupted {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
        public static int getRole(IInterrupted iInterrupted) {
            return 0;
        }

        public static boolean isValid(IInterrupted iInterrupted) {
            return true;
        }
    }

    int getRole();

    boolean isValid();

    void onContinue(int i);

    void onInterrupt(int i);

    public static class Stub implements IInterrupted {
        public final int mRole;

        @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
        public boolean isValid() {
            return true;
        }

        @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
        public void onContinue(int i) {
        }

        @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
        public void onInterrupt(int i) {
        }

        @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
        public int getRole() {
            return this.mRole;
        }

        public Stub(int i) {
            this.mRole = i;
        }
    }
}
