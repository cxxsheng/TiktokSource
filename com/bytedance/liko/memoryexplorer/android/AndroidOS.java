package com.bytedance.liko.memoryexplorer.android;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.memoryexplorer.util.CollectionsUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.util.Collection;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.ObjectReference;

/* loaded from: classes49.dex */
public class AndroidOS {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int SDK_INT = 0;
    public static String RELEASE = "";
    public static String MANUFACTURER = "";
    public static String MODEL = "";

    public static void parse(ISnapshot iSnapshot) {
        System.out.println("====== Android Device Info ======");
        parseAndroidBrand(iSnapshot);
        parseAndroidOsVersion(iSnapshot);
    }

    public static String resolveStaticString(Field field) {
        Object valueArray;
        try {
            valueArray = ((PrimitiveArrayImpl) ((ObjectReference) field.getValue()).getObject().resolveValue("value")).getValueArray();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.a.AndroidOS", "resolveStaticString", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (valueArray == null) {
            return "";
        }
        if (valueArray instanceof byte[]) {
            return new String((byte[]) valueArray);
        }
        if (valueArray instanceof char[]) {
            return new String((char[]) valueArray);
        }
        return "";
    }

    public static void parseAndroidBrand(ISnapshot iSnapshot) {
        try {
            Collection<IClass> classesByName = iSnapshot.getClassesByName("android.os.Build", false);
            if (CollectionsUtil.isEmpty(classesByName)) {
                return;
            }
            for (Field field : classesByName.iterator().next().getStaticFields()) {
                if (field.getName().equalsIgnoreCase("MANUFACTURER")) {
                    MANUFACTURER = resolveStaticString(field);
                    PrintStream printStream = System.out;
                    new StringBuilder();
                    printStream.println(O.C("Android MANUFACTURER Name : ", MANUFACTURER));
                }
                if (field.getName().equalsIgnoreCase("MODEL")) {
                    MODEL = resolveStaticString(field);
                    PrintStream printStream2 = System.out;
                    new StringBuilder();
                    printStream2.println(O.C("Android device : ", MODEL));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.a.AndroidOS", "parseAndroidBrand", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void parseAndroidOsVersion(ISnapshot iSnapshot) {
        try {
            Collection<IClass> classesByName = iSnapshot.getClassesByName("android.os.Build$VERSION", false);
            if (CollectionsUtil.isEmpty(classesByName)) {
                return;
            }
            for (Field field : classesByName.iterator().next().getStaticFields()) {
                field.getValue();
                if ("SDK_INT".equalsIgnoreCase(field.getName())) {
                    SDK_INT = ((Integer) field.getValue()).intValue();
                    System.out.println("Android SDK API : " + SDK_INT);
                }
                if (field.getName().equalsIgnoreCase("RELEASE")) {
                    RELEASE = resolveStaticString(field);
                    System.out.println("Android RELEASE version : " + RELEASE);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.a.AndroidOS", "parseAndroidOsVersion", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            SDK_INT = 28;
        }
    }
}
