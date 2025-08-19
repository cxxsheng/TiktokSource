package com.ss.android.socialbase.appdownloader.util.package_info;

/* loaded from: classes3.dex */
public interface XmlPullParser {
    public static final String[] TYPES = {"START_DOCUMENT", "END_DOCUMENT", "START_TAG", "END_TAG", "TEXT", "CDSECT", "ENTITY_REF", "IGNORABLE_WHITESPACE", "PROCESSING_INSTRUCTION", "COMMENT", "DOCDECL"};

    int getAttributeCount();

    String getAttributeName(int i);

    String getAttributeValue(int i);

    int getColumnNumber();

    int getEventType();

    int getLineNumber();

    String getName();

    String getNamespace();

    String getPositionDescription();

    String getText();

    boolean isWhitespace();

    int next();
}
