package com.bytedance.bdp.appbase.base.network;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class BdpMultipart {
    public final Map<String, String> LIZ;
    public final List<String> LIZIZ;
    public final List<FilePart> LIZJ;

    public static final class FilePart {
        public File LIZ;
        public String LIZIZ;

        public File getFile() {
            return this.LIZ;
        }

        public String getMimeType() {
            return this.LIZIZ;
        }

        public void setFile(File file) {
            this.LIZ = file;
        }

        public void setMimeType(String str) {
            this.LIZIZ = str;
        }

        public FilePart(File file, String str) {
            this.LIZ = file;
            this.LIZIZ = str;
        }
    }

    public BdpMultipart() {
    }

    public List<String> getFilePartNames() {
        return this.LIZIZ;
    }

    public List<FilePart> getFileParts() {
        return this.LIZJ;
    }

    public Map<String, String> getStringPartMap() {
        return this.LIZ;
    }

    public static final class Builder {
        public final Map<String, String> LIZ = new HashMap();
        public final List<String> LIZIZ = new ArrayList();
        public final List<FilePart> LIZJ = new ArrayList();

        public BdpMultipart build() {
            return new BdpMultipart(this.LIZ, this.LIZIZ, this.LIZJ);
        }

        public Builder addPart(String str, String str2) {
            ((HashMap) this.LIZ).put(str, str2);
            return this;
        }

        public Builder addPart(String str, FilePart filePart) {
            ((ArrayList) this.LIZIZ).add(str);
            ((ArrayList) this.LIZJ).add(filePart);
            return this;
        }
    }

    public BdpMultipart(Map map, List list, List list2) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
