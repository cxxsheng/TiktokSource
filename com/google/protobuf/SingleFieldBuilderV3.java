package com.google.protobuf;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessage.Builder;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes50.dex */
public class SingleFieldBuilderV3<MType extends AbstractMessage, BType extends AbstractMessage.Builder, IType extends MessageOrBuilder> implements AbstractMessage.BuilderParent {
    public BType builder;
    public boolean isClean;
    public MType message;
    public AbstractMessage.BuilderParent parent;

    public void dispose() {
        this.parent = null;
    }

    @Override // com.google.protobuf.AbstractMessage.BuilderParent
    public void markDirty() {
        onChanged();
    }

    public MType build() {
        this.isClean = true;
        return (MType) getMessage();
    }

    public IType getMessageOrBuilder() {
        BType btype = this.builder;
        if (btype != null) {
            return btype;
        }
        return this.message;
    }

    private void onChanged() {
        AbstractMessage.BuilderParent builderParent;
        if (this.builder != null) {
            this.message = null;
        }
        if (this.isClean && (builderParent = this.parent) != null) {
            builderParent.markDirty();
            this.isClean = false;
        }
    }

    public BType getBuilder() {
        if (this.builder == null) {
            BType btype = (BType) this.message.newBuilderForType(this);
            this.builder = btype;
            btype.mergeFrom(this.message);
            this.builder.markClean();
        }
        return this.builder;
    }

    public MType getMessage() {
        if (this.message == null) {
            this.message = (MType) this.builder.buildPartial();
        }
        return this.message;
    }

    public SingleFieldBuilderV3<MType, BType, IType> clear() {
        Message defaultInstanceForType;
        MType mtype = this.message;
        if (mtype != null) {
            defaultInstanceForType = mtype.getDefaultInstanceForType();
        } else {
            defaultInstanceForType = this.builder.getDefaultInstanceForType();
        }
        this.message = (MType) defaultInstanceForType;
        BType btype = this.builder;
        if (btype != null) {
            btype.dispose();
            this.builder = null;
        }
        onChanged();
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.protobuf.SingleFieldBuilderV3<MType, BType, IType> mergeFrom(MType r3) {
        /*
            r2 = this;
            BType extends com.google.protobuf.AbstractMessage$Builder r0 = r2.builder
            if (r0 != 0) goto L12
            MType extends com.google.protobuf.AbstractMessage r1 = r2.message
            com.google.protobuf.Message r0 = r1.getDefaultInstanceForType()
            if (r1 != r0) goto L12
            r2.message = r3
        Le:
            r2.onChanged()
            return r2
        L12:
            com.google.protobuf.AbstractMessage$Builder r0 = r2.getBuilder()
            r0.mergeFrom(r3)
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.SingleFieldBuilderV3.mergeFrom(com.google.protobuf.AbstractMessage):com.google.protobuf.SingleFieldBuilderV3");
    }

    public SingleFieldBuilderV3<MType, BType, IType> setMessage(MType mtype) {
        Internal.checkNotNull(mtype);
        this.message = mtype;
        BType btype = this.builder;
        if (btype != null) {
            btype.dispose();
            this.builder = null;
        }
        onChanged();
        return this;
    }

    public SingleFieldBuilderV3(MType mtype, AbstractMessage.BuilderParent builderParent, boolean z) {
        Internal.checkNotNull(mtype);
        this.message = mtype;
        this.parent = builderParent;
        this.isClean = z;
    }
}
