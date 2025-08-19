package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class FrameSpec extends Identifier {
    public static native void configAndCurrentRow(long j);

    public static native void configAndFollowing(long j, int i, long j2);

    public static native void configAndPreceding(long j, int i, long j2);

    public static native void configAndUnboundedFollowing(long j);

    public static native void configBetweenCurrentRow(long j);

    public static native void configBetweenFollowing(long j, int i, long j2);

    public static native void configBetweenPreceding(long j, int i, long j2);

    public static native void configBetweenUnboundedPreceding(long j);

    public static native void configCurrentRow(long j);

    public static native void configPreceding(long j, int i, long j2);

    public static native void configRange(long j);

    public static native void configRows(long j);

    public static native void configUnboundedPreceding(long j);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 30;
    }

    public FrameSpec andCurrentRow() {
        configAndCurrentRow(this.cppObj);
        return this;
    }

    public FrameSpec andUnboundedFollowing() {
        configAndUnboundedFollowing(this.cppObj);
        return this;
    }

    public FrameSpec betweenCurrentRow() {
        configBetweenCurrentRow(this.cppObj);
        return this;
    }

    public FrameSpec betweenUnboundedPreceding() {
        configBetweenUnboundedPreceding(this.cppObj);
        return this;
    }

    public FrameSpec currentRow() {
        configCurrentRow(this.cppObj);
        return this;
    }

    public FrameSpec range() {
        configRange(this.cppObj);
        return this;
    }

    public FrameSpec rows() {
        configRows(this.cppObj);
        return this;
    }

    public FrameSpec unboundedPreceding() {
        configUnboundedPreceding(this.cppObj);
        return this;
    }

    public FrameSpec() {
        this.cppObj = createCppObj();
    }

    public FrameSpec andFollowing(long j) {
        configAndFollowing(this.cppObj, 3, j);
        return this;
    }

    public FrameSpec andPreceding(long j) {
        configAndPreceding(this.cppObj, 3, j);
        return this;
    }

    public FrameSpec betweenFollowing(long j) {
        configBetweenFollowing(this.cppObj, 3, j);
        return this;
    }

    public FrameSpec betweenPreceding(long j) {
        configBetweenPreceding(this.cppObj, 3, j);
        return this;
    }

    public FrameSpec preceding(long j) {
        configPreceding(this.cppObj, 3, j);
        return this;
    }

    public FrameSpec andFollowing(ExpressionConvertible expressionConvertible) {
        configAndFollowing(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public FrameSpec andPreceding(ExpressionConvertible expressionConvertible) {
        configAndPreceding(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public FrameSpec betweenFollowing(ExpressionConvertible expressionConvertible) {
        configBetweenFollowing(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public FrameSpec betweenPreceding(ExpressionConvertible expressionConvertible) {
        configBetweenPreceding(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public FrameSpec preceding(ExpressionConvertible expressionConvertible) {
        configPreceding(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }
}
