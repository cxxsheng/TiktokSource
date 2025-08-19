package com.bytedance.hotfix.base;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class Constants {
    public static Class AddAnnotationClass;
    public static Class ModifyAnnotationClass;
    public static final List<String> NO_NEED_REFLECT_CLASS;
    public static final Set RFileClassSet;
    public static final String[] LIB_NAME_ARRAY = {"baksmali-2.1.2.jar", "smali-2.1.2.jar", "dx.jar"};
    public static final String PACKNAME_START = String.valueOf('L');
    public static final Boolean OBSCURE = Boolean.TRUE;
    public static boolean isLogging = true;

    static {
        HashSet hashSet = new HashSet();
        RFileClassSet = hashSet;
        hashSet.add("R$array");
        hashSet.add("R$xml");
        hashSet.add("R$styleable");
        hashSet.add("R$style");
        hashSet.add("R$string");
        hashSet.add("R$raw");
        hashSet.add("R$menu");
        hashSet.add("R$layout");
        hashSet.add("R$integer");
        hashSet.add("R$id");
        hashSet.add("R$drawable");
        hashSet.add("R$dimen");
        hashSet.add("R$color");
        hashSet.add("R$bool");
        hashSet.add("R$attr");
        hashSet.add("R$anim");
        hashSet.add("R$navigation");
        NO_NEED_REFLECT_CLASS = Arrays.asList("android.os.Bundle", "android.os.BaseBundle");
    }
}
