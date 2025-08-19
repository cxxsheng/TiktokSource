package com.dragon.reader.lib.datalevel.model;

import X.C186W;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class Catalog extends AbsExtra {
    public static final C186W Companion = new Object() { // from class: X.186W
    };
    public static final long serialVersionUID = -1621943758178L;
    public String catalogName;
    public String chapterId;
    public int level;
    public Catalog parent;
    public String version = "";
    public String contentMd5 = "";
    public LinkedList<Catalog> children = new LinkedList<>();
    public String href = "";
    public String fragmentId = "";
    public String volumeName = "";

    public final String getCatalogName() {
        return this.catalogName;
    }

    public final String getChapterId() {
        return this.chapterId;
    }

    public final LinkedList<Catalog> getChildren() {
        return this.children;
    }

    public final String getContentMd5() {
        return this.contentMd5;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final String getHref() {
        return this.href;
    }

    public final int getLevel() {
        return this.level;
    }

    public final Catalog getParent() {
        return this.parent;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVolumeName() {
        return this.volumeName;
    }

    public final Catalog getRoot() {
        return LIZ(this);
    }

    public final boolean hasParent() {
        if (this.parent != null) {
            return true;
        }
        return false;
    }

    public final boolean hasChildren() {
        boolean z;
        LinkedList<Catalog> linkedList = this.children;
        if (linkedList != null && !linkedList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setParent(Catalog catalog) {
        this.parent = catalog;
    }

    public final void setContentMd5(String str) {
        if (str == null) {
            str = "";
        }
        this.contentMd5 = str;
    }

    public final void setFragmentId(String str) {
        if (str == null) {
            str = "";
        }
        this.fragmentId = str;
    }

    public final void setHref(String str) {
        if (str == null) {
            str = "";
        }
        this.href = str;
    }

    public final void setVersion(String str) {
        if (str == null) {
            str = "";
        }
        this.version = str;
    }

    public final void setVolumeName(String str) {
        if (str == null) {
            str = "";
        }
        this.volumeName = str;
    }

    public static Catalog LIZ(Catalog catalog) {
        if (catalog.hasParent()) {
            Catalog catalog2 = catalog.parent;
            if (catalog2 == null) {
                Intrinsics.throwNpe();
            }
            return LIZ(catalog2);
        }
        return catalog;
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.chapterId);
        objectOutputStream.writeObject(this.catalogName);
        objectOutputStream.writeObject(this.version);
        objectOutputStream.writeObject(this.contentMd5);
        objectOutputStream.writeInt(this.level);
        objectOutputStream.writeObject(this.parent);
        objectOutputStream.writeObject(this.children);
        objectOutputStream.writeObject(this.href);
        objectOutputStream.writeObject(this.fragmentId);
        objectOutputStream.writeObject(this.volumeName);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object != null) {
            this.chapterId = (String) object;
            Object object2 = objectInputStream.readObject();
            if (object2 != null) {
                this.catalogName = (String) object2;
                Object object3 = objectInputStream.readObject();
                Object obj = "";
                if (object3 == null) {
                    object3 = "";
                }
                this.version = (String) object3;
                Object object4 = objectInputStream.readObject();
                if (object4 == null) {
                    object4 = "";
                }
                this.contentMd5 = (String) object4;
                this.level = objectInputStream.readInt();
                this.parent = (Catalog) objectInputStream.readObject();
                Object object5 = objectInputStream.readObject();
                if (object5 == null) {
                    object5 = new LinkedList();
                }
                this.children = (LinkedList) object5;
                Object object6 = objectInputStream.readObject();
                if (object6 == null) {
                    object6 = "";
                }
                this.href = (String) object6;
                Object object7 = objectInputStream.readObject();
                if (object7 == null) {
                    object7 = "";
                }
                this.fragmentId = (String) object7;
                Object object8 = objectInputStream.readObject();
                if (object8 != null) {
                    obj = object8;
                }
                this.volumeName = (String) obj;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public Catalog(String str, String str2) {
        this.chapterId = str;
        this.catalogName = str2;
    }
}
