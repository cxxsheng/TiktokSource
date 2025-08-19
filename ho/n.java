package ho;

/* loaded from: classes46.dex */
public final class n {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[b.values().length];
            LIZ = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                LIZ[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                LIZ[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        APP_INTENT,
        /* JADX INFO: Fake field, exist only in values array */
        FILE,
        BROWSER
    }

    public static int LIZ(b bVar) {
        int i = a.LIZ[bVar.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? -1 : 2;
        }
        return 1;
    }
}
