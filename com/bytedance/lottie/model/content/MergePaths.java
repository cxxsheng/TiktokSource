package com.bytedance.lottie.model.content;

import X.AbstractC2366631Hdq;
import X.C1900160zRD;
import X.C2366381HdR;
import X.InterfaceC2366131Hd2;
import X.InterfaceC2366391HdS;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class MergePaths implements InterfaceC2366131Hd2 {
    public final MergePathsMode LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergePaths{mode=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public enum MergePathsMode {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections;

        public static MergePathsMode forId(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return Merge;
                            }
                            return ExcludeIntersections;
                        }
                        return Intersect;
                    }
                    return Subtract;
                }
                return Add;
            }
            return Merge;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode) {
        this.LIZ = mergePathsMode;
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        if (!lottieDrawable.i) {
            C1900160zRD.LIZIZ("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new C2366381HdR(this);
    }
}
