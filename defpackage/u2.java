package defpackage;

import X.C1763950vtW;
import android.graphics.Rect;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceDetectInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import com.ss.android.vesdk.faceinfo.VEFaceAttribute;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class u2 {
    public static final ASSimpleFaceDetectInfo[] LIZ(VEFaceDetectInfo vEFaceDetectInfo) {
        Intrinsics.checkNotNullParameter(vEFaceDetectInfo, "<this>");
        C1763950vtW[] info = vEFaceDetectInfo.getInfo();
        if (info != null) {
            ArrayList arrayList = new ArrayList();
            for (C1763950vtW c1763950vtW : info) {
                if (c1763950vtW != null) {
                    Rect rect = c1763950vtW.LIZ;
                    Intrinsics.checkNotNullExpressionValue(rect, "getRect(...)");
                    arrayList.add(new ASSimpleFaceDetectInfo(rect, c1763950vtW.LIZIZ));
                }
            }
            ASSimpleFaceDetectInfo[] aSSimpleFaceDetectInfoArr = (ASSimpleFaceDetectInfo[]) arrayList.toArray(new ASSimpleFaceDetectInfo[0]);
            if (aSSimpleFaceDetectInfoArr != null) {
                return aSSimpleFaceDetectInfoArr;
            }
        }
        return new ASSimpleFaceDetectInfo[0];
    }

    public static final List<ASSimpleFaceInfo> LIZIZ(VEFaceAttributeInfo vEFaceAttributeInfo) {
        Intrinsics.checkNotNullParameter(vEFaceAttributeInfo, "<this>");
        ArrayList arrayList = new ArrayList();
        VEFaceAttribute[] info = vEFaceAttributeInfo.getInfo();
        if (info != null) {
            for (VEFaceAttribute vEFaceAttribute : info) {
                Intrinsics.checkNotNull(vEFaceAttribute);
                Intrinsics.checkNotNullParameter(vEFaceAttribute, "<this>");
                arrayList.add(new ASSimpleFaceInfo(vEFaceAttribute.getBoyProb()));
            }
        }
        return arrayList;
    }
}
